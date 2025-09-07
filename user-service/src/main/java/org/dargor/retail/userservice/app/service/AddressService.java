package org.dargor.retail.userservice.app.service;

import org.dargor.retail.userservice.app.dto.request.AddressCreationRequestDto;
import org.dargor.retail.userservice.core.model.AddressEntity;

import reactor.core.publisher.Mono;

public interface AddressService {

   Mono<AddressEntity> saveAddress(AddressCreationRequestDto addressDto);

}
