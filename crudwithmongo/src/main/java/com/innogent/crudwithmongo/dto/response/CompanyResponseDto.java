package com.innogent.crudwithmongo.dto.response;

import lombok.Data;
import java.util.List;

@Data
public class CompanyResponseDto {
    private String id;
    private String name;
    private List<String> employeesIds;
    private List<String> projectIds;
}
