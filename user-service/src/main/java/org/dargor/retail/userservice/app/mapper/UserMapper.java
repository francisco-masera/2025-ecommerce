package org.dargor.retail.userservice.app.mapper;

import org.dargor.retail.userservice.app.dto.request.UserCreationRequestDto;
import org.dargor.retail.userservice.app.dto.response.GetUserResponseDto;
import org.dargor.retail.userservice.app.dto.response.UserCreationResponseDto;
import org.dargor.retail.userservice.core.model.AddressEntity;
import org.dargor.retail.userservice.core.model.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapper {

   UserMapper MAPPER = Mappers.getMapper(UserMapper.class);

   @Mapping(target = "updatedAt", ignore = true)
   @Mapping(target = "status", ignore = true)
   @Mapping(target = "passwordResetToken", ignore = true)
   @Mapping(target = "passwordResetExpires", ignore = true)
   @Mapping(target = "loginAttempts", ignore = true)
   @Mapping(target = "lockoutUntil", ignore = true)
   @Mapping(target = "lastLogin", ignore = true)
   @Mapping(target = "id", ignore = true)
   @Mapping(target = "emailVerified", ignore = true)
   @Mapping(target = "emailVerificationToken", ignore = true)
   @Mapping(target = "deletedAt", ignore = true)
   @Mapping(target = "createdAt", ignore = true)
   UserEntity toUserEntity(UserCreationRequestDto userCreationRequestDto);

   UserCreationResponseDto toUserCreationResponseDto(UserEntity userEntity, AddressEntity address);

   GetUserResponseDto toGetUserResponseDto(UserEntity userEntity);

   @Mapping(target = "address", ignore = true)
   UserCreationResponseDto toUserCreationResponseDto(UserEntity userEntity);
}
