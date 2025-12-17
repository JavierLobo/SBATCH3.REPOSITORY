package com.javierlobo.sb3.auditoria.domain.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor @AllArgsConstructor
public class ErrorRecordDto {

    private String timestamp;
    private String errorType;
    private String errorMessage;
    private Integer lineNumber;
    private String rawInput;
    private PersonasDto itemData;
    private String jobId;
    private String stepName;
    private Map<String, Object> jobParameters;

}