package com.innogent.crudwithmongo.dto.request;

import lombok.Data;

@Data
public class EmployeeRequestDto {
    private String id;
    private String name;
    private String department;
    private Double salary;
    private String companyId;
    private String projectId;
}
