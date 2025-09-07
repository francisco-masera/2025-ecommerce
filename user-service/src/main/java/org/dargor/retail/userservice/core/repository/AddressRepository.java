package org.dargor.retail.userservice.core.repository;

import java.util.UUID;

import org.dargor.retail.userservice.core.model.AddressEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends R2dbcRepository<AddressEntity, UUID> {

}