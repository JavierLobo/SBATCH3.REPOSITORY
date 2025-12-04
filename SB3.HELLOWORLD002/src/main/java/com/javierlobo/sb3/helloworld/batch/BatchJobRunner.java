package com.javierlobo.sb3.helloworld.batch;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;

/**
 * Lanza el job definido por XML en startup respetando su localización actual.
 * Busca un bean con id "SB3.HELLOWORLD001" (el id usado en el XML) y lo lanza.
 */
@Component
public class BatchJobRunner implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(BatchJobRunner.class);

    private ApplicationContext ctx;

    private JobLauncher jobLauncher;

    public BatchJobRunner(ApplicationContext ctx, JobLauncher jobLauncher) {
        this.ctx = ctx;
        this.jobLauncher = jobLauncher;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        final String jobBeanName = "SB3.HELLOWORLD001";

        if (!ctx.containsBean(jobBeanName)) {
            log.info("No existe el bean de job '{}' en el contexto — no se lanzará ningún job.", jobBeanName);
            return;
        }

        Job job = ctx.getBean(jobBeanName, Job.class);

        log.info("Iniciando job '{}'...", jobBeanName);
        JobExecution execution = jobLauncher.run(job, new JobParametersBuilder()
                .addLong("time", System.currentTimeMillis())
                .toJobParameters());

        log.info("Job finalizado con estado: {}", execution.getStatus());
    }
}
