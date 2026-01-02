package com.innogent.crudwithmongo.mapper;

import com.innogent.crudwithmongo.dto.request.ProjectRequestDto;
import com.innogent.crudwithmongo.dto.response.ProjectResponseDto;
import com.innogent.crudwithmongo.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponseDto toDto(Project project);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "companyId", ignore = true)
    @Mapping(target = "employeeIds", ignore = true)
    Project toEntity(ProjectRequestDto projectRequestDto);

    @Mapping(target = "projectDescription", ignore = true)
    @Mapping(target = "projectName", ignore = true)
    @Mapping(target = "id", ignore = true)
    Project updateToEntity(ProjectRequestDto projectRequestDto);

}
