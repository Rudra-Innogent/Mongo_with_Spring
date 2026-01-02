package com.innogent.crudwithmongo.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "company")
public class Company {
    @Id
    private String id;
    private String name;
    private List<String> employeesIds;
    private List<String> projectIds;

}

