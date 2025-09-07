package org.dargor.retail.userservice.app.dto.response;

import lombok.Builder;

@Builder
public record UserCreationResponseDto(String email, AddressCreationResponseDto address) {

}
