package com.vmware.vapi.cis.authn;

import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.internal.security.SecurityUtil;
import com.vmware.vapi.saml.SamlToken;
import com.vmware.vapi.security.AuthenticationHandler;
import com.vmware.vapi.security.PrincipalId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang.Validate;

public class SamlTokenAuthnHandler implements AuthenticationHandler {
   private static final String INVALID_AUTHN_MSG = "Authentication data not found";
   public static final String SAML_TOKEN_KEY = "saml_token";
   public static final String ERROR_KEY = "saml_error";

   public void authenticate(ExecutionContext.SecurityContext ctx, AsyncHandle<AuthenticationHandler.AuthenticationResult> asyncHandle) {
      Validate.notNull(ctx);
      Validate.notNull(asyncHandle);
      Map<String, Object> requestData = (Map)SecurityUtil.narrowType(ctx.getProperty("security_processor_metadata"), Map.class);
      if (requestData == null) {
         asyncHandle.setError(new RuntimeException("Authentication data not found"));
      } else {
         SamlToken token = (SamlToken)SecurityUtil.narrowType(requestData.get("saml_token"), SamlToken.class);
         Exception error = (Exception)SecurityUtil.narrowType(requestData.get("saml_error"), Exception.class);
         if (error == null && token != null) {
            asyncHandle.setResult(new SamlTokenAuthnHandler.AuthnResultImpl(token));
         } else {
            asyncHandle.setError(new RuntimeException("Authentication data not found", error));
         }
      }
   }

   public List<String> supportedAuthenticationSchemes() {
      return Collections.unmodifiableList(Arrays.asList("com.vmware.vapi.std.security.saml_hok_token", "com.vmware.vapi.std.security.saml_bearer_token"));
   }

   private class PrincipalIdImpl implements PrincipalId {
      private final String name;
      private final String domain;

      private PrincipalIdImpl(com.vmware.vapi.saml.PrincipalId principal) {
         this.name = principal.getName();
         this.domain = principal.getDomain();
      }

      public String getName() {
         return this.name;
      }

      public String getDomain() {
         return this.domain;
      }

      // $FF: synthetic method
      PrincipalIdImpl(com.vmware.vapi.saml.PrincipalId x1, Object x2) {
         this(x1);
      }
   }

   private final class AuthnResultImpl extends AuthenticationHandler.AuthenticationResult {
      private final PrincipalId subject;
      private final List<PrincipalId> groupList;
      private final SamlToken token;

      private AuthnResultImpl(SamlToken token) {
         this.groupList = new ArrayList();

         assert token != null;

         this.subject = SamlTokenAuthnHandler.this.new PrincipalIdImpl(token.getSubject());
         Iterator i$ = token.getGroupList().iterator();

         while(i$.hasNext()) {
            com.vmware.vapi.saml.PrincipalId group = (com.vmware.vapi.saml.PrincipalId)i$.next();
            this.groupList.add(SamlTokenAuthnHandler.this.new PrincipalIdImpl(group));
         }

         this.token = token;
      }

      public PrincipalId getUser() {
         return this.subject;
      }

      public List<PrincipalId> getGroups() {
         return this.groupList;
      }

      public ExecutionContext.SecurityContext getSecurityContext() {
         return new SamlTokenSecurityContext(this.token);
      }

      // $FF: synthetic method
      AuthnResultImpl(SamlToken x1, Object x2) {
         this(x1);
      }
   }
}
