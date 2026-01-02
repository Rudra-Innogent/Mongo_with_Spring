package com.innogent.crudwithmongo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
import java.util.Objects;

@Data
@Document(collection = "project")
public class Project {
    @Id
    private String id;
    private String projectName;
    private String projectDescription;
    private List<String> employeeIds;
    private String companyId;

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Project project)) return false;
        return Objects.equals(id, project.id) && Objects.equals(projectName, project.projectName)
                && Objects.equals(projectDescription, project.projectDescription)
                && Objects.equals(employeeIds, project.employeeIds)
                && Objects.equals(companyId, project.companyId);
    }

}
