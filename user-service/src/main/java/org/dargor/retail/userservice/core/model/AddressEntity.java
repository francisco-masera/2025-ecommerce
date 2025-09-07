package org.dargor.retail.userservice.core.model;

import java.time.LocalDateTime;
import java.util.UUID;

import org.dargor.retail.userservice.core.utils.enums.AddressType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "address", catalog = "retail", schema = "users")
public class AddressEntity {

   @Id
   @GeneratedValue(strategy = GenerationType.UUID)
   @Column(nullable = false)
   @JdbcTypeCode(SqlTypes.UUID)
   private UUID id;

   private boolean isDefault;

   private String street;

   private String city;

   private String state;

   private String zipCode;

   private String country;

   private String countryCode;

   private LocalDateTime createdAt;

   private LocalDateTime updatedAt;

   private AddressType addressType;

   @OneToOne
   @JoinColumn(name = "user_id")
   private UserEntity user;

}