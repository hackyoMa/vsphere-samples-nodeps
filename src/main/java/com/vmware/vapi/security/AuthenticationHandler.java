package com.vmware.vapi.security;

import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.ExecutionContext;
import java.util.List;

public interface AuthenticationHandler {
   void authenticate(ExecutionContext.SecurityContext var1, AsyncHandle<AuthenticationHandler.AuthenticationResult> var2);

   List<String> supportedAuthenticationSchemes();

   public abstract static class AuthenticationResult {
      public abstract PrincipalId getUser();

      public abstract List<PrincipalId> getGroups();

      public ExecutionContext.SecurityContext getSecurityContext() {
         return null;
      }
   }
}
