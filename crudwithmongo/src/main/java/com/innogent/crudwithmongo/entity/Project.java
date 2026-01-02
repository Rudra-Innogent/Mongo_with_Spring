package com.innogent.crudwithmongo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "project")
public class Project {
    @Id
    private String id;
    private String projectName;
    private String projectDescription;
    private List<String> employeeIds;
    private String companyId;

}
