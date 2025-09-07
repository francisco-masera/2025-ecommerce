package org.dargor.retail.userservice.core.repository;

import java.util.UUID;

import org.dargor.retail.userservice.core.model.AuthenticationSessionEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthenticationSessionRepository extends R2dbcRepository<AuthenticationSessionEntity, UUID> {

}