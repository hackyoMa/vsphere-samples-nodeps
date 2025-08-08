package com.vmware.vapi.diagnostics;

import com.vmware.vapi.core.ExecutionContext;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

public class LogDiagnosticUtil {
   public static final String OPERATION_ID = "opId";
   private static final Set<String> DIAG_CTX_KEYS = Collections.singleton("opId");

   public static Map<String, String> getDiagnosticContext(ExecutionContext ctx) {
      if (ctx != null && ctx.retrieveApplicationData() != null) {
         String opId = ctx.retrieveApplicationData().getProperty("opId");
         return opId == null ? Collections.emptyMap() : Collections.singletonMap("opId", opId);
      } else {
         return Collections.emptyMap();
      }
   }

   public static Set<String> getDiagnosticKeys() {
      return DIAG_CTX_KEYS;
   }
}
