package com.vmware.vapi.cis.authn;

import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.saml.ConfirmationType;
import com.vmware.vapi.saml.SamlToken;
import java.security.PrivateKey;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang.Validate;

public final class SamlTokenSecurityContext implements ExecutionContext.SecurityContext {
   public static final String SAML_TOKEN_ID = "samlToken";
   public static final String PRIVATE_KEY_ID = "privateKey";
   private final Map<String, Object> props = new HashMap();

   public SamlTokenSecurityContext(SamlToken token, PrivateKey privateKey) {
      Validate.notNull(token);
      if (token.getConfirmationType() == ConfirmationType.HOLDER_OF_KEY) {
         Validate.notNull(privateKey);
      }

      this.props.put("samlToken", token);
      this.props.put("privateKey", privateKey);
      this.props.put("authn_scheme_id", privateKey != null ? "com.vmware.vapi.std.security.saml_hok_token" : "com.vmware.vapi.std.security.saml_bearer_token");
   }

   public SamlTokenSecurityContext(SamlToken token) {
      Validate.notNull(token);
      this.props.put("samlToken", token);
      boolean isHok = token.getConfirmationType() == ConfirmationType.HOLDER_OF_KEY;
      this.props.put("authn_scheme_id", isHok ? "com.vmware.vapi.std.security.saml_hok_token" : "com.vmware.vapi.std.security.saml_bearer_token");
   }

   public Object getProperty(String key) {
      Validate.notNull(key);
      return this.props.get(key);
   }

   public Map<String, Object> getAllProperties() {
      return Collections.unmodifiableMap(this.props);
   }
}
