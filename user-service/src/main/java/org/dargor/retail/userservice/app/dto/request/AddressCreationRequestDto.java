package org.dargor.retail.userservice.app.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record AddressCreationRequestDto(@NotBlank String street,
                                        @NotBlank String city,
                                        @NotBlank String state,
                                        @NotBlank String zipCode,
                                        @NotBlank String country) {

}
