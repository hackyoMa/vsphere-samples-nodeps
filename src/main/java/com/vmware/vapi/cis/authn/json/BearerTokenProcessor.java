package com.vmware.vapi.cis.authn.json;

import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.dsig.json.SecurityContextProcessor;
import com.vmware.vapi.saml.SamlToken;
import java.util.HashMap;
import java.util.Map;

public final class BearerTokenProcessor extends SecurityContextProcessor {
   public boolean isSchemeSupported(String requestedScheme) {
      return requestedScheme.equalsIgnoreCase("com.vmware.vapi.std.security.saml_bearer_token");
   }

   public Map<String, Object> getSecurityContextProperties(ExecutionContext.SecurityContext ctx) {
      Map<String, Object> result = new HashMap();
      result.put("schemeId", "com.vmware.vapi.std.security.saml_bearer_token");
      SamlToken samlToken = (SamlToken)ctx.getProperty("samlToken");
      result.put("samlToken", samlToken.toXml());
      return result;
   }
}
