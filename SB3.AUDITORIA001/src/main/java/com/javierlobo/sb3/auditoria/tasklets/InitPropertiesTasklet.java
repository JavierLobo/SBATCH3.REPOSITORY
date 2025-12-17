package com.javierlobo.sb3.auditoria.tasklets;

import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.batch.repeat.RepeatStatus;

public class InitPropertiesTasklet implements Tasklet {
    @Override
    public RepeatStatus execute(StepContribution contr, ChunkContext cxt) throws Exception {
        ExecutionContext jobCtx = cxt.getStepContext().getStepExecution().getJobExecution().getExecutionContext();
        jobCtx.putString("NuevoUsuario", "FulanoDeLosMenganos");
        return RepeatStatus.FINISHED;
    }
}