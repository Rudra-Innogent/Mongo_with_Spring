package com.innogent.crudwithmongo.dto.response;

import lombok.Data;

import java.util.List;
@Data
public class ProjectResponseDto {
    private String id;
    private String projectName;
    private String projectDescription;
    private List<String> employeeIds;
    private String companyId;
}
