package org.dargor.retail.userservice.app.mapper;

import org.dargor.retail.userservice.app.dto.response.AddressCreationResponseDto;
import org.dargor.retail.userservice.core.model.AddressEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AddressMapper {

   AddressMapper MAPPER = Mappers.getMapper(AddressMapper.class);


   AddressCreationResponseDto toAddressCreationResponseDto(AddressEntity addressEntity);
}
