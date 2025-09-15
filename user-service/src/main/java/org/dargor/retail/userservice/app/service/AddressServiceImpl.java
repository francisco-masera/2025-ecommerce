package org.dargor.retail.userservice.app.service;

import java.time.LocalDateTime;

import org.dargor.retail.userservice.app.client.ZippopotamClient;
import org.dargor.retail.userservice.app.dto.request.AddressCreationRequestDto;
import org.dargor.retail.userservice.app.dto.response.ZippopotamusLocationResponseDto;
import org.dargor.retail.userservice.app.mapper.AddressMapper;
import org.dargor.retail.userservice.core.model.AddressEntity;
import org.dargor.retail.userservice.core.repository.AddressRepository;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@Service("addressService")
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

   private final AddressMapper addressMapper;

   private final AddressRepository addressRepository;

   private final ZippopotamClient zippopotamClient;

   @Override
   public Mono<AddressEntity> saveAddress(AddressCreationRequestDto request) {
      return Mono.just(request).flatMap(this::persistAddress);
   }

   private Mono<AddressEntity> persistAddress(AddressCreationRequestDto request) {
      return resolveCountryCode(request.country()).map(countryCode -> AddressEntity
                  .builder()
                  .street(request.street())
                  .city(request.city())
                  .state(request.state())
                  .zipCode(request.zipCode())
                  .country(request.country()).countryCode(countryCode)
                  .createdAt(LocalDateTime.now())
                  .build()).flatMap(addressRepository::save).onErrorResume(error -> {
         log.error("Failed to save address: {}", error.getMessage());
         return Mono.error(new RuntimeException(String.format("Failed to save address: %s", error.getMessage())));
      }).doOnSuccess(address -> log.info("Address saved successfully: {}", address));
   }

   private Mono<String> resolveCountryCode(String request) {
      return zippopotamClient.getLocationInfo(request).map(ZippopotamusLocationResponseDto::postCode);
   }
}
