package com.javierlobo.sb3.auditoria.domain.dtos;

import lombok.Data;

@Data
public class PersonasDto {

    private String name;
    private String surname;
    private String birthDate;
    private String email;
    private String phoneNumber;
    private String address;
    private String postalCode;
    private String country;
    private String city;
    private String createdAt;
    private String lastModified;
    
}
