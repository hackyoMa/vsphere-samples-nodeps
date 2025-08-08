package com.vmware.vapi.security;

import com.vmware.vapi.core.ExecutionContext;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import org.apache.commons.lang.Validate;

public final class SessionSecurityContext implements ExecutionContext.SecurityContext {
   public static final String SESSION_ID_KEY = "sessionId";
   private final char[] sessionId;

   public SessionSecurityContext(char[] sessionId) {
      Validate.notNull(sessionId, "'sessionId' must not be null");
      Validate.isTrue(sessionId.length > 0, "'sessionId' must not be empty");
      this.sessionId = Arrays.copyOf(sessionId, sessionId.length);
   }

   public Object getProperty(String key) {
      if ("sessionId".equals(key)) {
         return this.sessionId;
      } else {
         return "authn_scheme_id".equals(key) ? "com.vmware.vapi.std.security.session_id" : null;
      }
   }

   public Map<String, Object> getAllProperties() {
      return Collections.singletonMap("sessionId", this.sessionId);
   }

   public char[] getSessionId() {
      return Arrays.copyOf(this.sessionId, this.sessionId.length);
   }

   public static SessionSecurityContext newInstance(ExecutionContext.SecurityContext context) {
      Validate.notNull(context);
      String sessionIdStr = getAsString(context.getProperty("sessionId"));
      char[] sessionId = sessionIdStr == null ? getAsCharArr(context.getProperty("sessionId")) : sessionIdStr.toCharArray();
      return sessionId != null ? new SessionSecurityContext(sessionId) : null;
   }

   private static String getAsString(Object value) {
      return value instanceof String ? (String)value : null;
   }

   private static char[] getAsCharArr(Object value) {
      return value instanceof char[] ? (char[])((char[])value) : null;
   }
}
