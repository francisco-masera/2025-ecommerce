package org.dargor.retail.userservice.app.utils.user;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PasswordEncodingUtil {

   private PasswordEncoder passwordEncoder() {
      return new BCryptPasswordEncoder(12);
   }

   public String encodePassword(String password) {
      return passwordEncoder().encode(password);
   }

   public boolean checkPassword(String password, String encodedPassword) {
      return passwordEncoder().matches(password, encodedPassword);
   }

}
