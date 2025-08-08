package com.vmware.vapi.dsig.json;

import com.vmware.vapi.core.ExecutionContext;
import java.util.HashMap;
import java.util.Map;

public final class JsonUserPassProcessor extends SecurityContextProcessor {
   public boolean isSchemeSupported(String requestedScheme) {
      return requestedScheme.equalsIgnoreCase("com.vmware.vapi.std.security.user_pass");
   }

   public Map<String, Object> getSecurityContextProperties(ExecutionContext.SecurityContext ctx) {
      HashMap<String, Object> props = new HashMap();
      props.put("schemeId", "com.vmware.vapi.std.security.user_pass");
      props.put("userName", ctx.getProperty("userName"));
      props.put("password", ctx.getProperty("password"));
      return props;
   }
}
