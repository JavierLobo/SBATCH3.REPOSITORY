package com.javierlobo.sb3.parametros;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ImportResource;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Qualifier;

@EnableBatchProcessing
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@ImportResource({
    "classpath:com/javierlobo/sb3/parametros/bean/spring-batch-app-job.xml"
})
public class ApplicationLauncher {

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(ApplicationLauncher.class);
    
    public static void main(String[] args) {
        SpringApplication.run(ApplicationLauncher.class, args);
    }

    @Bean
    public CommandLineRunner launchJob(JobLauncher jobLauncher, @Qualifier("SB3.PARAMETROS001") Job job) {
        return args -> {
            log.info("Lanzando job SB3.PARAMETROS001 desde ApplicationLauncher...");

            JobParametersBuilder builder = new JobParametersBuilder()
                .addLong("timestamp", System.currentTimeMillis());

            for (String arg : args) {
                String trimmed = arg.startsWith("-") ? arg.substring(1) : arg;
                String[] kv = trimmed.split("=", 2);
                if (kv.length == 2) {
                    builder.addString(kv[0], kv[1]);
                }
            }

            JobExecution exec = jobLauncher.run(job, builder.toJobParameters());
            log.info("Job finalizado con estado: {}", exec.getStatus());
        };
    }
}