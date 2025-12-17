package com.javierlobo.sb3.auditoria.domain.jsons;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

import java.util.Map;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)  // Excluye campos null
public class ErrorRecordJson {

    @JsonProperty("timestamp")
    private String timestamp;

    @JsonProperty("errorType")
    private String errorType;

    @JsonProperty("errorMessage")
    private String errorMessage;

    @JsonProperty("lineNumber")
    private Integer lineNumber;

    @JsonProperty("rawInput")
    private String rawInput;

    @JsonProperty("itemData")
    private PersonasJson itemData;  // Reutilizar PersonasDto

    @JsonProperty("jobId")
    private String jobId;

    @JsonProperty("stepName")
    private String stepName;

    @JsonProperty("jobParameters")
    private Map<String, Object> jobParameters;

    // Getters y setters (o usar Lombok @Data)
    // ... (agregar todos)
}