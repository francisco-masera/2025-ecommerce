package org.dargor.retail.userservice.app.dto.response;

import org.dargor.retail.userservice.core.utils.enums.AddressType;

import lombok.Builder;

@Builder
public record UserProfileCreationResponseDto(String firstName, String lastName, String email, String phoneNumber, AddressType addressType) {

}
