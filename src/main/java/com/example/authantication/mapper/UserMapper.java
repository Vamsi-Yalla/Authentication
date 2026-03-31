package com.example.authantication.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

import com.example.authantication.dto.UserDto;
import com.example.authantication.entity.User;

@Mapper(componentModel = "spring")
@Component
public interface UserMapper {
	
	@Mapping(target="accountNonExpired",ignore = true)
	@Mapping(target="accountNonLocked",ignore = true)
	@Mapping(target="credentialsNonExpired",ignore = true)
	@Mapping(target="enabled",ignore = true)
	UserDto entityToDto(User user);
	
	User dtoToEntity(UserDto dto);
	
}
