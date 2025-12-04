package com.javierlobo.sb3.helloworld;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.ImportResource;

import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.JobExecution;

import java.util.logging.Logger;

@EnableBatchProcessing
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@ImportResource({
    "classpath:com/javierlobo/sb3/helloworld/bean/spring-batch-app-job.xml"
})
public class ApplicationLauncher {

    private static final Logger log = Logger.getLogger(ApplicationLauncher.class.getName());

    public static void main(String[] args) {
        SpringApplication.run(ApplicationLauncher.class, args);
    }

    @Bean
    public CommandLineRunner launchJob(JobLauncher jobLauncher, @Qualifier("SB3.HELLOWORLD001") Job job) {
        return args -> {
            log.info("Lanzando job SB3.HELLOWORLD001 desde ApplicationLauncher...");
            JobExecution exec = jobLauncher.run(job, new JobParametersBuilder()
                .addLong("timestamp", System.currentTimeMillis())
                .toJobParameters());
            log.info("Job finalizado con estado: " + exec.getStatus());
        };
    }
}