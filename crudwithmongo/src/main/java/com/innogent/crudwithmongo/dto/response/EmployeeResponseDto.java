package com.innogent.crudwithmongo.dto.response;

import lombok.Data;

@Data
public class EmployeeResponseDto {
    private String id;
    private String name;
    private String department;
    private Double salary;
    private String companyId;
    private String projectId;
}
