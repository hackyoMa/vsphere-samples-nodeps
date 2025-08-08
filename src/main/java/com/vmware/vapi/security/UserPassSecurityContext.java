package com.vmware.vapi.security;

import com.vmware.vapi.core.ExecutionContext;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang.Validate;

public final class UserPassSecurityContext implements ExecutionContext.SecurityContext {
   public static final String USER_KEY = "userName";
   public static final String PASSWORD_KEY = "password";
   private final Map<String, Object> properties = new HashMap();

   public UserPassSecurityContext(String user, char[] password) {
      Validate.notNull(user);
      Validate.notNull(password);
      this.properties.put("userName", user);
      this.properties.put("password", password);
      this.properties.put("authn_scheme_id", "com.vmware.vapi.std.security.user_pass");
   }

   public Object getProperty(String key) {
      return this.properties.get(key);
   }

   public Map<String, Object> getAllProperties() {
      return Collections.unmodifiableMap(this.properties);
   }

   public String getUser() {
      return (String)this.properties.get("userName");
   }

   public char[] getPassword() {
      return (char[])((char[])this.properties.get("password"));
   }

   public static UserPassSecurityContext getInstance(ExecutionContext.SecurityContext context) {
      Validate.notNull(context);
      String user = getAsString(context.getProperty("userName"));
      String passString = getAsString(context.getProperty("password"));
      char[] pass = passString == null ? getAsCharArr(context.getProperty("password")) : passString.toCharArray();
      return user != null && pass != null ? new UserPassSecurityContext(user, pass) : null;
   }

   private static String getAsString(Object value) {
      return value != null && value instanceof String ? (String)value : null;
   }

   private static char[] getAsCharArr(Object value) {
      return value != null && value instanceof char[] ? (char[])((char[])value) : null;
   }
}
