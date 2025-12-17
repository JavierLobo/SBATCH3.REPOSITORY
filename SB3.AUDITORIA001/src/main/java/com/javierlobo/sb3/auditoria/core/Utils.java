package com.javierlobo.sb3.auditoria.core;

import java.util.Map;

import org.springframework.batch.core.JobParameter;

public class Utils {

    private Utils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /** Returns a string representation of the job parameters map. 
     * Ej: "key1=value1, key2=value2"
     * 
     * @param params Map of job parameters
     * @return String representation of the job parameters
     */
    public static String getMapParamsAsString(Map<String, JobParameter> params) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, JobParameter> entry : params.entrySet()) {
            sb.append(entry.getKey())
              .append("=")
              .append(entry.getValue().getValue().toString())
              .append(", ");
        }
        // Remove last comma and space
        if (sb.length() > 2) {
            sb.setLength(sb.length() - 2);
        }
        return sb.toString();
    }
}
