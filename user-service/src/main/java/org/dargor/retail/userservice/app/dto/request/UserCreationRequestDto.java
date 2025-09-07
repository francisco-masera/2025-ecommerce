package org.dargor.retail.userservice.app.dto.request;

import org.dargor.retail.userservice.core.utils.enums.UserRoleType;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record UserCreationRequestDto(
      @Email String email,
      @NotBlank String password,
      @NotBlank String username,
      AddressCreationRequestDto address,
      UserRoleType role) {

}
