package org.dargor.retail.userservice.core.model;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

import org.dargor.retail.userservice.core.utils.enums.UserRoleType;
import org.dargor.retail.userservice.core.utils.enums.UserStatusType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@Entity
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "user", catalog = "retail", schema = "users")
public class UserEntity implements UserDetails {

   @Id
   @GeneratedValue(strategy = GenerationType.UUID)
   @Column(nullable = false)
   @JdbcTypeCode(SqlTypes.UUID)
   private UUID id;

   private String email;

   private String username;

   private String password;

   private boolean emailVerified;

   private String emailVerificationToken;

   private String passwordResetToken;

   private LocalDateTime passwordResetExpires;

   private LocalDateTime lastLogin;

   private Integer loginAttempts;

   private LocalDateTime lockoutUntil;

   private LocalDateTime createdAt;

   private LocalDateTime updatedAt;

   private LocalDateTime deletedAt;

   private UserStatusType status;

   private UserRoleType role;

   @Override
   public Collection<? extends GrantedAuthority> getAuthorities() {
      return List.of(new SimpleGrantedAuthority(role.name()));
   }

   @Override
   public boolean isEnabled() {
      return status.equals(UserStatusType.ACTIVE);
   }
}
