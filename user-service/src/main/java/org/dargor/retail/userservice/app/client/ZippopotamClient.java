package org.dargor.retail.userservice.app.client;

import org.dargor.retail.userservice.app.dto.response.ZippopotamusLocationResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@RequiredArgsConstructor
@Service("zippopotamClient")
public class ZippopotamClient {

   private final WebClient webClient;

   @Value("${zippopotam.api.base-url}")
   private String baseUrl;

   /**
    * Retrieves location information for a given US zip code from the Zippopotam API.
    *
    * @param zipCode The US zip code to look up
    * @return A Mono containing the location information as a JSON string
    */
   public Mono<ZippopotamusLocationResponseDto> getLocationInfo(String zipCode) {
      log.debug("Fetching location info for zip code: {}", zipCode);
      return webClient
            .get()
            .uri(baseUrl + "/us/{zipCode}", zipCode)
            .retrieve()
            .bodyToMono(ZippopotamusLocationResponseDto.class)
            .onErrorResume(error -> {
               log.error("Failed to fetch location info for zip code {}: {}", zipCode, error.getMessage());
               return Mono.error(
                     new RuntimeException(String.format("Failed to fetch location info for zip code %s: %s", zipCode, error.getMessage())));
            })
            .doOnSuccess(response -> {
               log.info("Location info for zip code {} fetched successfully: {}", zipCode, response);
            });
   }

}
