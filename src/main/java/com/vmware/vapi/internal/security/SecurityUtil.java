package com.vmware.vapi.internal.security;

import com.vmware.vapi.core.ExecutionContext;
import java.util.Collections;
import java.util.Map;

public final class SecurityUtil {
   public static <T> T narrowType(Object o, Class<T> expectedClass) {
      return expectedClass.isInstance(o) ? expectedClass.cast(o) : null;
   }

   public static ExecutionContext.SecurityContext createDefaultSecurityContext(Map<String, Object> props) {
      final Map<String, Object> scProps = props != null ? Collections.unmodifiableMap(props) : Collections.emptyMap();
      return new ExecutionContext.SecurityContext() {
         public Object getProperty(String key) {
            return scProps.get(key);
         }

         public Map<String, Object> getAllProperties() {
            return scProps;
         }
      };
   }
}
