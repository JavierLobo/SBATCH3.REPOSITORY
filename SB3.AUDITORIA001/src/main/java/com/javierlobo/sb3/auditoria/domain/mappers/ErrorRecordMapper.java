package com.javierlobo.sb3.auditoria.domain.mappers;

import org.mapstruct.Mapper;

import com.javierlobo.sb3.auditoria.domain.dtos.ErrorRecordDto;
import com.javierlobo.sb3.auditoria.domain.dtos.PersonasDto;
import com.javierlobo.sb3.auditoria.domain.jsons.ErrorRecordJson;
import com.javierlobo.sb3.auditoria.domain.jsons.PersonasJson;

@Mapper(componentModel = "spring")
public interface ErrorRecordMapper {
    
    ErrorRecordJson toErrorRecordJson(ErrorRecordDto errorRecordDto);

    PersonasJson toPersonasJson(PersonasDto PersonasDto);

}
