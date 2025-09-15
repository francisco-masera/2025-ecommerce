package org.dargor.retail.userservice.app.service;

import java.time.LocalDateTime;

import org.dargor.retail.userservice.app.dto.request.UserCreationRequestDto;
import org.dargor.retail.userservice.app.dto.response.GetUserResponseDto;
import org.dargor.retail.userservice.app.dto.response.UserCreationResponseDto;
import org.dargor.retail.userservice.app.mapper.UserMapper;
import org.dargor.retail.userservice.app.utils.user.PasswordEncodingUtil;
import org.dargor.retail.userservice.core.model.UserEntity;
import org.dargor.retail.userservice.core.repository.UserRepository;
import org.dargor.retail.userservice.core.utils.enums.UserStatusType;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@Service("userService")
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

   private final UserRepository userRepository;

   private final UserMapper userMapper = UserMapper.MAPPER;

   private final PasswordEncodingUtil passwordEncodingUtil;

   private final AddressService addressService;

   public Mono<GetUserResponseDto> findByUsernameAndPassword(String username, String password) {
      log.info("Finding user with username {} and password", username);
      return userRepository
            .findByUsernameAndPassword(username, passwordEncodingUtil.encodePassword(password))
            .map(userMapper::toGetUserResponseDto)
            .onErrorResume(error -> {
               log.error("Failed to find user with username {} and password", username);
               return Mono.error(new RuntimeException(String.format("Failed to get user with username %s: %s", username, error.getMessage())));
            })
            .doOnSuccess(response -> log.info("Found user with username {} and password", username));
   }

   public Mono<GetUserResponseDto> findByEmailAndPassword(String email, String password) {
      log.info("Finding user with email {} and password", email);
      return userRepository
            .findByEmailAndPassword(email, passwordEncodingUtil.encodePassword(password))
            .map(userMapper::toGetUserResponseDto)
            .onErrorResume(error -> {
               log.error("Failed to find user with email {} and password", email);
               return Mono.error(new RuntimeException(String.format("Failed to get user with email %s: %s", email, error.getMessage())));
            })
            .doOnSuccess((response) -> log.info("Found user with email {} and password", email));
   }

   @Transactional
   public Mono<UserCreationResponseDto> createUser(UserCreationRequestDto request) {
      log.info("Creating user with email {} and username {}", request.email(), request.username());
      return Mono
            .just(request)
            .flatMap(this::checkEmailExists)
            .flatMap(this::persistUser)
            .doOnSuccess(response -> log.info("Created user with email {} and username {}", request.email(), request.username()));
   }

   private Mono<UserCreationRequestDto> checkEmailExists(UserCreationRequestDto request) {
      log.info("Checking if user with email {} already exists", request.email());
      return userRepository.existsByEmail(request.email()).flatMap(exists -> {
         if (exists) {
            log.error("User with email {} already exists", request.email());
            return Mono.error(new RuntimeException(String.format("User with email %s already exists", request.email())));
         }
         return Mono.just(request);
      }).doOnSuccess(response -> log.info("User with email {} doesn't exist. Good to proceed.", request.email()));
   }

   private Mono<UserCreationResponseDto> persistUser(UserCreationRequestDto request) {
      log.info("Persisting user with email {}", request.email());
      return Mono
            .fromCallable(() -> {
               String hashedPassword = passwordEncodingUtil.encodePassword(request.password());
               UserEntity userEntity = userMapper.toUserEntity(request);
               userEntity.setPassword(hashedPassword);
               userEntity.setCreatedAt(LocalDateTime.now());
               userEntity.setStatus(UserStatusType.PENDING_VERIFICATION);
               return userEntity;
            })
            .flatMap(userRepository::save)
            .onErrorResume(error -> {
               log.error("Failed to persist user with email {}", request.email());
               return Mono.error(new RuntimeException(String.format("Failed to persist user with email %s: %s", request.email(), error.getMessage())));
            })
            .flatMap(userEntity -> addressService
                  .saveAddress(request.address())
                  .map(address -> userMapper.toUserCreationResponseDto(userEntity, address)))
            .doOnSuccess(response -> log.info("Successfully persisted user with email {}", request.email()));
   }

}
