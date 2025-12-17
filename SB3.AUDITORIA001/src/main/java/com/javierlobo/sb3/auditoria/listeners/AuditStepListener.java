package com.javierlobo.sb3.auditoria.listeners;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.JobParameter;
import org.springframework.batch.core.listener.StepExecutionListenerSupport;

import com.javierlobo.sb3.auditoria.core.Utils;

public class AuditStepListener extends StepExecutionListenerSupport {
    private static final Logger log = Logger.getLogger(AuditStepListener.class.getName());
    private Instant start;

    @Override
    public void beforeStep(StepExecution stepExecution) {
        start = Instant.now();
        Map<String,JobParameter> params = stepExecution.getJobParameters().getParameters();
        if (log.isLoggable(Level.INFO)) {
            log.log(Level.INFO, "Step {{StepName}} start params=[{{params}}]"
                .replace("{{StepName}}", stepExecution.getStepName())
                .replace("{{params}}", params.isEmpty() ? "[Sin parametros]" : Utils.getMapParamsAsString(params)));
        }
    }

    @Override
    public ExitStatus afterStep(StepExecution stepExecution) {
        Instant end = Instant.now();
        long millis = Duration.between(start, end).toMillis();
        Map<String,JobParameter> params = stepExecution.getJobExecution().getJobParameters().getParameters();

        if (log.isLoggable(Level.INFO)) {
            log.log(Level.INFO, "Step {{StepName}} end status={{status}} duration={{duration}}ms read={{readCount}} write={{writeCount}} skip={{skipCount}} params=[{{params}}]"
                .replace("{{StepName}}", stepExecution.getStepName())
                .replace("{{status}}", stepExecution.getStatus().toString())
                .replace("{{duration}}", String.valueOf(millis))
                .replace("{{readCount}}", String.valueOf(stepExecution.getReadCount()))
                .replace("{{writeCount}}", String.valueOf(stepExecution.getWriteCount()))
                .replace("{{skipCount}}", String.valueOf(stepExecution.getSkipCount()))
                .replace("{{params}}", params.isEmpty() ? "[Sin parametros]" : Utils.getMapParamsAsString(params)));
        }
        return stepExecution.getExitStatus();
    }
}
