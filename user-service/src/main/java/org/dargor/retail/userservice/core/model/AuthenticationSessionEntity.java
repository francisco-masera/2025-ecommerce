package org.dargor.retail.userservice.core.model;

import java.time.LocalDateTime;
import java.util.UUID;

import org.dargor.retail.userservice.core.utils.enums.DeviceType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "authentication_session", catalog = "retail", schema = "users")
public class AuthenticationSessionEntity {

   @Id
   @GeneratedValue(strategy = GenerationType.UUID)
   @Column(nullable = false)
   @JdbcTypeCode(SqlTypes.UUID)
   private UUID id;

   private String ipAddress;

   private boolean isActive;

   private DeviceType deviceType;

   private LocalDateTime createdAt;

   private LocalDateTime expiresAt;

   private LocalDateTime lastUsedAt;

   @ManyToOne(fetch = FetchType.LAZY)
   @JoinColumn(name = "user_id")
   private UserEntity user;

}
