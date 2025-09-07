package org.dargor.retail.userservice.app.controller;

import org.dargor.retail.userservice.app.dto.request.UserCreationRequestDto;
import org.dargor.retail.userservice.app.dto.response.UserCreationResponseDto;
import org.dargor.retail.userservice.app.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/users")
public class UserController {

   private final UserService userService;

   @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
   public ResponseEntity<Mono<UserCreationResponseDto>> createUser(@RequestBody UserCreationRequestDto request) {
      log.info("Creating user {}", request);
      Mono<UserCreationResponseDto> response = userService.createUser(request);
      log.info("User created successfully {}", response);
      return new ResponseEntity<>(response, HttpStatus.CREATED);
   }

}
