package com.innogent.crudwithmongo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "employee")
@Data
public class Employee {
    @Id
    private String id;
    private String name;
    private String department;
    private Double salary;
    private String companyId;
    private String projectId;

}
