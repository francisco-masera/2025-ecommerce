package org.dargor.retail.userservice.app.service;

import org.dargor.retail.userservice.app.dto.request.UserCreationRequestDto;
import org.dargor.retail.userservice.app.dto.response.GetUserResponseDto;
import org.dargor.retail.userservice.app.dto.response.UserCreationResponseDto;

import reactor.core.publisher.Mono;

public interface UserService {

   Mono<GetUserResponseDto> findByUsernameAndPassword(String username, String password);

   Mono<GetUserResponseDto> findByEmailAndPassword(String email, String password);

   Mono<UserCreationResponseDto> createUser(UserCreationRequestDto userCreationRequestDto);
}
