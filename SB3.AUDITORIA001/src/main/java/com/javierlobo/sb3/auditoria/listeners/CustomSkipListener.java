package com.javierlobo.sb3.auditoria.listeners;

import java.util.Collections;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.SkipListener;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.AfterStep;
import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.batch.core.listener.StepExecutionListenerSupport;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Instant;
import java.util.HashMap;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.javierlobo.sb3.auditoria.domain.dtos.ErrorRecordDto;
import com.javierlobo.sb3.auditoria.domain.mappers.ErrorRecordMapper;
import com.javierlobo.sb3.auditoria.domain.dtos.PersonasDto;
import com.javierlobo.sb3.auditoria.domain.jsons.ErrorRecordJson;

public class CustomSkipListener extends StepExecutionListenerSupport implements SkipListener<PersonasDto, PersonasDto> {

    private static final Logger log = Logger.getLogger(CustomSkipListener.class.getName());

    private static final ObjectMapper objectMapper = new ObjectMapper();

    @Autowired
    private ErrorRecordMapper errorRecordMapper;

    private ErrorRecordDto errorRecordDto;

    private FlatFileItemWriter<String> errorWriter;

    private StepExecution stepExecution;

    private CustomSkipListener(ErrorRecordMapper errorRecordMapper) {
        this.errorRecordMapper = errorRecordMapper;
    }

    public void setErrorWriter(FlatFileItemWriter<String> errorWriter) {
        this.errorWriter = errorWriter;
    }

    @BeforeStep
    public void beforeStep(StepExecution stepExecution) {
        this.stepExecution = stepExecution;
        errorWriter.open(stepExecution.getExecutionContext());
    }

    @AfterStep
    public ExitStatus afterStep(StepExecution stepExecution) {
        if (errorWriter != null) 
            errorWriter.close();
        return ExitStatus.COMPLETED;
    }

    @Override
    public void onSkipInRead(Throwable t) {
        log.log(Level.INFO, "Saltada fila en LECTURA → {0}", t.getMessage());
        String rawInput = extractRawLine(t);
        Integer lineNumber = extractLineNumber(t);
        writeErrorLine("READ", t.getMessage(), lineNumber, rawInput, null);
    }

    @Override
    public void onSkipInProcess(PersonasDto item, Throwable t) {
        log.log(Level.INFO, "Saltado item en PROCESS → {0} | Error: {1}", new Object[] { item, t.getMessage() });
        writeErrorLine("PROCESS", t.getMessage(), null, null, item);
    }

    @Override
    public void onSkipInWrite(PersonasDto item, Throwable t) {
        log.log(Level.INFO, "Saltado item en ESCRITURA → {0} | Error: {1}", new Object[] { item, t.getMessage() });
        writeErrorLine("WRITE", t.getMessage(), null, null, item);
    }

    private void writeErrorLine(String errorType, String errorMessage, Integer lineNumber, String rawInput, PersonasDto item) {
        try {
            if (errorWriter != null) {
                errorRecordDto = new ErrorRecordDto(Instant.now().toString(),
                    errorType, errorMessage, lineNumber, rawInput, item,
                    stepExecution.getJobExecution().getJobInstance().getJobName(),
                    "process-step", new HashMap<>());
                
                // Serializar a JSON y escribir
                ErrorRecordJson error = errorRecordMapper.toErrorRecordJson(errorRecordDto);
                String jsonLine = objectMapper.writeValueAsString(error);
                errorWriter.write(Collections.singletonList(jsonLine));
            } else {
                log.log(Level.SEVERE, "El errorWriter no ha sido inyectado correctamente.");
            }
        } catch (Exception e) {
            log.log(Level.SEVERE, "Error al escribir en archivo de errores: {0}", e.getMessage());
        }
    }

    private String extractRawLine(Throwable t) {
        String message = t.getMessage();
        if (message != null && message.contains("input=[")) {
            int start = message.indexOf("input=[") + 7;
            int end = message.indexOf("]", start);
            if (end > start) {
                return message.substring(start, end);
            }
        }
        return null;
    }

    private Integer extractLineNumber(Throwable t) {
        String message = t.getMessage();
        if (message != null && message.contains("line: ")) {
            String[] parts = message.split("line: ");
            if (parts.length > 1) {
                try {
                    String lineStr = parts[1].split(" ")[0];
                    return Integer.parseInt(lineStr);
                } catch (NumberFormatException e) {
                    // Ignore
                }
            }
        }
        return null;
    }
}