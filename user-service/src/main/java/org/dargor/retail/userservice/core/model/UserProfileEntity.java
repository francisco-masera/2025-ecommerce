package org.dargor.retail.userservice.core.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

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
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "user_profile", catalog = "retail", schema = "users")
public class UserProfileEntity {

   @Id
   @GeneratedValue(strategy = GenerationType.UUID)
   @Column(nullable = false)
   @JdbcTypeCode(SqlTypes.UUID)
   private UUID id;

   private String name;

   private String lastName;

   private String email;

   private LocalDate dateOfBirth;

   private String phoneNumber;

   private String phoneVerified;

   private String language;

   private String currency;

   private String timezone;

   private LocalDateTime createdAt;

   private LocalDateTime updatedAt;

   @OneToOne
   @JoinColumn(name = "profile_id")
   private UserEntity profile;

}