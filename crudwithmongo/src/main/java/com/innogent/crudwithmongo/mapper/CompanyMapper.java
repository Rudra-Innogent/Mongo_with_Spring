package com.innogent.crudwithmongo.mapper;

import com.innogent.crudwithmongo.dto.request.CompanyRequestDto;
import com.innogent.crudwithmongo.dto.response.CompanyResponseDto;
import com.innogent.crudwithmongo.entity.Company;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CompanyMapper {

    CompanyResponseDto toDto(Company company);

    @Mapping(target="id", ignore=true)
    Company toEntity(CompanyRequestDto companyRequestDto);
}
