package org.dargor.retail.userservice.app.dto.request;

import org.dargor.retail.userservice.core.utils.enums.AddressType;

import lombok.Builder;

@Builder
public record UserProfileCreationRequestDto(String firstName, String lastName, String email, String phoneNumber, AddressType addressType) {

}
