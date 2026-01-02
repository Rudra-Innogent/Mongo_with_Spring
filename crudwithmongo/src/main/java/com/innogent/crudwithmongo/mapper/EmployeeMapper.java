package com.innogent.crudwithmongo.mapper;

import com.innogent.crudwithmongo.dto.request.EmployeeRequestDto;
import com.innogent.crudwithmongo.dto.response.EmployeeResponseDto;
import com.innogent.crudwithmongo.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    EmployeeResponseDto toDto(Employee employee);

    @Mapping(target="id", ignore=true)
    Employee toEntity(EmployeeRequestDto employeeRequestDto);
}
