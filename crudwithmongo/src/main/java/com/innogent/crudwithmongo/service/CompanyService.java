package com.innogent.crudwithmongo.service;

import com.innogent.crudwithmongo.dto.request.CompanyRequestDto;
import com.innogent.crudwithmongo.dto.response.CompanyResponseDto;
import com.innogent.crudwithmongo.dto.response.EmployeeResponseDto;
import com.innogent.crudwithmongo.dto.response.ProjectResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CompanyService {
    CompanyResponseDto create(CompanyRequestDto companyRequestDto);

    CompanyResponseDto update(String companyId, List<String> employeeIds, List<String> projectIds);

    CompanyResponseDto delete(String id);

    CompanyResponseDto findById(String id);

    List<CompanyResponseDto> findAll();

    List<EmployeeResponseDto> findAllEmployeesByCompanyId(String companyId);

    List<ProjectResponseDto> findAllProjectsByCompanyId(String companyId);
}
