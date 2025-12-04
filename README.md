# SBATCH3.REPOSITORY

Coleccion de ejemplos de Spring Batch 3 con Spring Boot 2.7.

Proyectos:
- SB3.HELLOWORLD001: Hello World que lanza el job via CommandLineRunner y JobLauncher usando configuracion XML y un tasklet que escribe en log.
- SB3.HELLOWORLD002: Hello World que lanza el job al arrancar con un ApplicationRunner (BatchJobRunner) que detecta el bean del job en el contexto y lo ejecuta.
