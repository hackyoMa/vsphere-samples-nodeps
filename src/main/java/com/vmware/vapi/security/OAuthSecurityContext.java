package com.vmware.vapi.security;

import com.vmware.vapi.core.ExecutionContext;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang.Validate;

public final class OAuthSecurityContext implements ExecutionContext.SecurityContext {
   public static final String ACCESS_TOKEN = "accessToken";
   private final Map<String, Object> properties = new HashMap();

   public OAuthSecurityContext(char[] accessToken) {
      Validate.notNull(accessToken);
      this.properties.put("accessToken", accessToken);
      this.properties.put("authn_scheme_id", "com.vmware.vapi.std.security.oauth");
   }

   public Object getProperty(String key) {
      return this.properties.get(key);
   }

   public Map<String, Object> getAllProperties() {
      return Collections.unmodifiableMap(this.properties);
   }

   public char[] getAccessToken() {
      return (char[])((char[])this.properties.get("accessToken"));
   }

   public static OAuthSecurityContext newInstance(ExecutionContext.SecurityContext context) {
      Validate.notNull(context);
      Object accessTokenObj = context.getProperty("accessToken");
      if (accessTokenObj instanceof String) {
         return new OAuthSecurityContext(((String)accessTokenObj).toCharArray());
      } else {
         return accessTokenObj instanceof char[] ? new OAuthSecurityContext((char[])((char[])accessTokenObj)) : null;
      }
   }
}
