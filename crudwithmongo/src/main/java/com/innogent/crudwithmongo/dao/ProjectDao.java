package com.innogent.crudwithmongo.dao;

import com.innogent.crudwithmongo.entity.Employee;
import com.innogent.crudwithmongo.entity.Project;
import com.innogent.crudwithmongo.repository.ProjectRepository;
import com.innogent.crudwithmongo.service.serviceImpl.ProjectServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectDao {
    @Autowired
    private ProjectRepository projectRepository;

    public Project create(Project project) {
        return projectRepository.save(project);
    }

    public void delete(String id) {
        projectRepository.delete(findById(id));
    }

    public Project findById(String id) {
        return projectRepository.findById(id).orElseThrow();
    }

    public List<Project> findAllProject() {
        return projectRepository.findAll();
    }

    public Project update(Project project) {
        return projectRepository.save(project);
    }

}
