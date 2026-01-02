package com.innogent.crudwithmongo.dto.request;

import java.util.List;

import lombok.Data;

@Data
public class ProjectRequestDto {

    private String id;
    private String projectName;
    private String projectDescription;
    private List<String> employeeIds;
    private String companyId;
}
