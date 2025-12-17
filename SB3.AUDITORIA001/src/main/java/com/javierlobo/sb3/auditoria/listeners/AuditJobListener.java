package com.javierlobo.sb3.auditoria.listeners;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.logging.Level;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.batch.core.JobParameter;
import org.springframework.batch.core.JobParameters;
import com.javierlobo.sb3.auditoria.core.Utils;

import lombok.Data;
import lombok.extern.java.Log;

@Data
@Log
public class AuditJobListener implements JobExecutionListener {

    private Instant start;

    @Override
    public void beforeJob(JobExecution jobExecution) {
        start = Instant.now();
        JobParameters  jobParams = jobExecution.getJobParameters();
        Map<String, JobParameter> params = jobParams.getParameters();
        log.log(Level.INFO, "Job {{JobName}} start params=[{{JobParameters}}]"
            .replace( "{{JobName}}", jobExecution.getJobInstance().getJobName())
            .replace("{{JobParameters}}", params.isEmpty() ? "[Sin parametros]" : Utils.getMapParamsAsString(params)));
    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        Instant end = Instant.now();
        long millis = Duration.between(start, end).toMillis();

        Map<String, JobParameter> params = jobExecution.getJobParameters().getParameters();
        log.log(Level.INFO, "Job {{JobName}} end status={{Status}} duration={{Duration}}ms exitStatus={{ExitStatus}} params=[{{JobParameters}}]"
            .replace( "{{JobName}}", jobExecution.getJobInstance().getJobName())
            .replace("{{Status}}", jobExecution.getStatus().toString())
            .replace("{{Duration}}", String.valueOf(millis))
            .replace("{{ExitStatus}}", jobExecution.getExitStatus().toString())
            .replace("{{JobParameters}}", params.isEmpty() ? "[Sin parametros]" : Utils.getMapParamsAsString(params)));
    }
}
