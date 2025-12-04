package com.javierlobo.sb3.helloworld.tasklets;

import java.util.logging.Logger;

import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.lang.Nullable;

public class TaskletHelloWorld implements Tasklet{

    private static final Logger log = Logger.getLogger(TaskletHelloWorld.class.getName());

    @Override
    @Nullable
    public RepeatStatus execute(StepContribution arg0, ChunkContext arg1) throws Exception {
        log.info("Hello World from Tasklet!");
        return RepeatStatus.FINISHED;
    }

}
