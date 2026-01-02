package com.innogent.crudwithmongo.service;

import com.innogent.crudwithmongo.dto.request.EmployeeRequestDto;
import com.innogent.crudwithmongo.dto.response.EmployeeResponseDto;
import com.innogent.crudwithmongo.dto.response.ProjectResponseDto;

import java.util.List;

public interface EmployeeService {
    EmployeeResponseDto create(EmployeeRequestDto employeeRequestDto);

    EmployeeResponseDto update(String employeeId, String projectId, String companyId);

    void delete(String id);

    EmployeeResponseDto findById(String id);

    List<EmployeeResponseDto> findAll();

    ProjectResponseDto getProjectByEmployeeIdViaProjectRepo(String employeeId);

    ProjectResponseDto getProjectByEmployeeIdViaEmployeeRepo(String employeeId);
}
