package org.dargor.retail.userservice.app.dto.response;

import org.dargor.retail.userservice.core.utils.enums.AddressType;

import lombok.Builder;

@Builder
public record AddressCreationResponseDto(String street, String city, String state, String zipCode, AddressType addressType) {

}
