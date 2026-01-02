//package com.innogent.crudwithmongo.mapper;
//
//import com.innogent.crudwithmongo.dto.request.UserRequestDto;
//import com.innogent.crudwithmongo.dto.response.UserResponseDto;
//import com.innogent.crudwithmongo.entity.User;
//import org.mapstruct.Mapper;
//import org.mapstruct.Mapping;
//
//@Mapper(componentModel = "spring")
//public interface UserMapper {
//
//    UserResponseDto toDto(User user);
//
//    @Mapping(target = "id", ignore = true)
//    User toEntity(UserRequestDto request);
//}
