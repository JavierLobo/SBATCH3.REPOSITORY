package com.javierlobo.sb3.parametros.tasklets;

import java.util.Map;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.lang.Nullable;

public class TaskletShowParams implements Tasklet{

    private static final String NO_DEFINIDO = "NO DEFINIDO";

    private static final Logger log = Logger.getLogger(TaskletShowParams.class.getName());

    @Override
    @Nullable
    public RepeatStatus execute(StepContribution arg0, ChunkContext chunkContext) throws Exception {

        Map<String,Object> params = chunkContext.getStepContext().getJobParameters();

        Optional<String> entorno = Optional.ofNullable(params.get("entorno").toString());
        Optional<String> fecha = Optional.ofNullable(params.get("fecha").toString());
        Optional<String> hora = Optional.ofNullable(params.get("hora").toString());
        Optional<String> usuario = Optional.ofNullable(params.get("usuario").toString());
        log.info("Parámetros recibidos:");

        log.log(Level.INFO, "entorno  = {0}", entorno.orElse(NO_DEFINIDO));
        log.log(Level.INFO, "fecha    = {0}", fecha.orElse(NO_DEFINIDO));
        log.log(Level.INFO, "hora     = {0}", hora.orElse(NO_DEFINIDO));
        log.log(Level.INFO, "usuario  = {0}", usuario.orElse(NO_DEFINIDO));

        log.info("Hello World from Tasklet!");
        return RepeatStatus.FINISHED;
    }

}
