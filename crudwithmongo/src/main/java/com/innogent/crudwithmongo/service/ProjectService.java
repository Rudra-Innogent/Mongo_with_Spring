package com.innogent.crudwithmongo.service;

import com.innogent.crudwithmongo.dto.request.ProjectRequestDto;
import com.innogent.crudwithmongo.dto.response.ProjectResponseDto;
import com.innogent.crudwithmongo.entity.Project;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface ProjectService {

    public ProjectResponseDto create(ProjectRequestDto projectRequestDto);

    public ProjectResponseDto delete(String id);

    public ProjectResponseDto findById(String id);

    public List<ProjectResponseDto> findAllProject();

    public List<String> getAllEmployeeIdsByProjectId(String projectId);

    public ProjectResponseDto update(String projectId, String companyId, List<String> employeeIds) ;
}
