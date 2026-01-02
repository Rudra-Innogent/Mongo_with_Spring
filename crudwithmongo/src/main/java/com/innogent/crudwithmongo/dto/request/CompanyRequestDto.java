package com.innogent.crudwithmongo.dto.request;

import lombok.Data;
import java.util.List;

@Data
public class CompanyRequestDto {
    private String id;
    private String name;
    private List<String> employeesIds;
    private List<String> projectIds;
}
