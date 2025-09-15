package org.dargor.retail.userservice.app.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ZippopotamusLocationResponseDto(String postCode) {

}
