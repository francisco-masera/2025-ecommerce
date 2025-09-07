package org.dargor.retail.userservice.core.repository;

import java.util.UUID;

import org.dargor.retail.userservice.core.model.UserEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

import reactor.core.publisher.Mono;

@Repository
public interface UserRepository extends R2dbcRepository<UserEntity, UUID> {

   Mono<Boolean> existsByEmail(String email);

   Mono<UserEntity> findByEmail(String email);

   Mono<UserEntity> findByEmailAndPassword(String email, String password);

   Mono<UserEntity> findByUsername(String username);

   Mono<UserEntity> findByUsernameAndPassword(String username, String password);
}
