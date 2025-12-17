package com.javierlobo.sb3.auditoria.tasklets;

import java.util.Map;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.lang.Nullable;

public class AuditTasklet implements Tasklet{

    private static final String NO_DEFINIDO = "NO DEFINIDO";
    private static final String ENTORNO = "entorno";
    private static final String USUARIO = "usuario";
    private static final String FECHA = "fecha";
    private static final String HORA = "hora";

    private static final Logger log = Logger.getLogger(AuditTasklet.class.getName());

    @Override
    @Nullable
    public RepeatStatus execute(StepContribution arg0, ChunkContext chunkContext) throws Exception {

        Map<String,Object> params = chunkContext.getStepContext().getJobParameters();

        Optional<String> entorno = Optional.ofNullable((String) params.get(ENTORNO));
        Optional<String> fecha = Optional.ofNullable((String) params.get(FECHA));
        Optional<String> hora = Optional.ofNullable((String) params.get(HORA));
        Optional<String> usuario = Optional.ofNullable((String) params.get(USUARIO));

        log.log(Level.INFO, "Parámetros recibidos:");
        log.log(Level.INFO, "entorno  = {0}", entorno.orElse(NO_DEFINIDO));
        log.log(Level.INFO, "fecha    = {0}", fecha.orElse(NO_DEFINIDO));
        log.log(Level.INFO, "hora     = {0}", hora.orElse(NO_DEFINIDO));
        log.log(Level.INFO, "usuario  = {0}", usuario.orElse(NO_DEFINIDO));

        return RepeatStatus.FINISHED;
    }

}
