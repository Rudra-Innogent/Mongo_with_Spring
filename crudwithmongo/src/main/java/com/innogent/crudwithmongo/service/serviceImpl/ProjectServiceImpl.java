package com.innogent.crudwithmongo.service.serviceImpl;

import com.innogent.crudwithmongo.dao.ProjectDao;
import com.innogent.crudwithmongo.dto.request.ProjectRequestDto;
import com.innogent.crudwithmongo.dto.response.ProjectResponseDto;
import com.innogent.crudwithmongo.entity.Project;
import com.innogent.crudwithmongo.mapper.ProjectMapper;
import com.innogent.crudwithmongo.repository.ProjectRepository;
import com.innogent.crudwithmongo.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectDao projectDao;
    @Autowired
    ProjectMapper projectMapper;

    @Override
    public ProjectResponseDto create(ProjectRequestDto projectRequestDto) {
       return projectMapper.toDto(projectDao.create(projectMapper.toEntity(projectRequestDto)));

    }

    @Override
    public ProjectResponseDto delete(String id) {
        Project project = projectDao.findById(id);
        if (project != null) {
                projectDao.delete(id);
        }
        return projectMapper.toDto(project);
    }

    @Override
    public ProjectResponseDto findById(String id) {
        return projectMapper.toDto(projectDao.findById(id));
    }

    @Override
    public List<ProjectResponseDto> findAllProject() {
        return projectDao.findAllProject()
                .stream().map(project->projectMapper.toDto(project)).toList();
    }

    @Override
    public List<String> getAllEmployeeIdsByProjectId(String projectId) {
        return projectDao.findById(projectId).getEmployeeIds();
    }

    @Override
    public ProjectResponseDto update(String projectId, String companyId, List<String> employeeIds) {
        Project project = projectDao.findById(projectId);
        nullCheck(companyId, employeeIds, project);
        return projectMapper.toDto(projectDao.update(project));
    }

    private void nullCheck(String companyId, List<String> employeeIds, Project project) {
        if (companyId != null && !companyId.isEmpty()) {
            project.setCompanyId(companyId);
        }

        if (project.getEmployeeIds() == null) {
            project.setEmployeeIds(new ArrayList<>());
        }

        if (employeeIds != null && !employeeIds.isEmpty()) {
            for (String employeeId : employeeIds) {
                if (!project.getEmployeeIds().contains(employeeId)) {
                    project.getEmployeeIds().add(employeeId);
                }
            }
        }
    }
}
