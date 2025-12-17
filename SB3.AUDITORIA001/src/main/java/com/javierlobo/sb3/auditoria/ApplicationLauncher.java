package com.javierlobo.sb3.auditoria;

import org.springframework.context.annotation.ImportResource;
import org.springframework.context.support.FileSystemXmlApplicationContext;

import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.launch.JobLauncher;

@EnableBatchProcessing
@ImportResource({
    "com.javierlobo.sb3.auditoria"
})
public class ApplicationLauncher {
   
   private static final Logger log = Logger.getLogger(ApplicationLauncher.class.getName());

    public static void main(String[] args) {
        FileSystemXmlApplicationContext context = new FileSystemXmlApplicationContext(
            "src/main/java/com/javierlobo/sb3/auditoria/bean/spring-batch-app-job.xml",
            "src/main/java/com/javierlobo/sb3/auditoria/bean/spring-batch-app-resource.xml",
            "src/main/java/com/javierlobo/sb3/auditoria/bean/spring-batch-app-context.xml"
        );

        JobLauncher jobLauncher = context.getBean(JobLauncher.class);
        Job job = context.getBean("SB3.AUDITORIA001", Job.class);

        try {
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
            log.log(Level.INFO, "Job finalizado con estado: {0}", exec.getStatus());

        } catch (Exception e) {
            log.log(Level.INFO, "ERROR: {0}", e.getMessage());
            
        } finally {
            context.close();
        }
    }
}