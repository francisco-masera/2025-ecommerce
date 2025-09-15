package org.dargor.retail.userservice.app.controller;

import org.dargor.retail.userservice.app.dto.request.UserCreationRequestDto;
import org.dargor.retail.userservice.app.dto.response.GetUserResponseDto;
import org.dargor.retail.userservice.app.dto.response.UserCreationResponseDto;
import org.dargor.retail.userservice.app.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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

   /**
    * Create a user.
    *
    * @param request The user creation request
    * @return A mono containing the created user, or Mono.error if the user already exists.
    */
   @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
   public ResponseEntity<Mono<UserCreationResponseDto>> createUser(@RequestBody UserCreationRequestDto request) {
      log.info("Creating user {}", request);
      Mono<UserCreationResponseDto> response = userService.createUser(request).doOnSuccess(user -> log.info("User created successfully {}", user));
      return new ResponseEntity<>(response, HttpStatus.CREATED);
   }

   /**
    * Retrieve a user by its username and password.
    * @param username the username of the user to retrieve.
    * @param password the password of the user to retrieve.
    * @return a Mono of GetUserResponseDto containing the user if found, or Mono.error if not found.
    */
   @GetMapping
   public ResponseEntity<Mono<GetUserResponseDto>> getUserByUsernameAndPassword(@RequestParam String username, @RequestParam String password) {
      log.info("Starting to find user with username: {}", username);
      Mono<GetUserResponseDto> response = userService
            .findByUsernameAndPassword(username, password)
            .doOnSuccess(user -> log.info("Successfully found user with username: {}", username));
      return new ResponseEntity<>(response, HttpStatus.OK);
   }

   /**
    * Retrieve a user by its email and password.
    * @param email the email of the user to retrieve.
    * @return a Mono of GetUserResponseDto containing the user if found, or Mono.error if not found.
    */
   @GetMapping
   public ResponseEntity<Mono<GetUserResponseDto>> getUserByEmailAndPassword(@RequestParam String email, @RequestParam String password) {
      log.info("Finding user with email {} and password", email);
      Mono<GetUserResponseDto> response = userService
            .findByEmailAndPassword(email, password)
            .doOnSuccess(user -> log.info("Successfully found user with email: {}", email));
      return new ResponseEntity<>(response, HttpStatus.OK);
   }
}
