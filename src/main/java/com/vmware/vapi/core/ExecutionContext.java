package com.vmware.vapi.core;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ExecutionContext implements Serializable {
   private static final long serialVersionUID = 1L;
   private final transient ExecutionContext.SecurityContext securityContext;
   private final transient ExecutionContext.ApplicationData applicationData;

   public ExecutionContext() {
      this((ExecutionContext.ApplicationData)null, (ExecutionContext.SecurityContext)null);
   }

   public ExecutionContext(ExecutionContext.SecurityContext securityContext) {
      this((ExecutionContext.ApplicationData)null, securityContext);
   }

   public ExecutionContext(ExecutionContext.ApplicationData wireData, ExecutionContext.SecurityContext securityContext) {
      this.applicationData = wireData;
      this.securityContext = securityContext;
   }

   public ExecutionContext.ApplicationData retrieveApplicationData() {
      return this.applicationData;
   }

   public ExecutionContext.SecurityContext retrieveSecurityContext() {
      return this.securityContext;
   }

   public interface SecurityContext {
      String AUTHENTICATION_SCHEME_ID = "authn_scheme_id";
      String AUTHENTICATION_DATA_ID = "authn_data_id";

      Object getProperty(String var1);

      Map<String, Object> getAllProperties();
   }

   public static class ApplicationData {
      public static final String USER_AGENT_KEY = "$userAgent";
      private Map<String, String> wireData;

      public ApplicationData() {
         this.wireData = Collections.unmodifiableMap(new HashMap());
      }

      public ApplicationData(Map<String, String> data) {
         this.wireData = Collections.unmodifiableMap(new HashMap(data));
      }

      public String getProperty(String key) {
         return (String)this.wireData.get(key);
      }

      public Map<String, String> getAllProperties() {
         return this.wireData;
      }
   }
}
