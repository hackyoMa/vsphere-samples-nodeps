package com.vmware.vapi.diagnostics;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.lang.Validate;
import org.slf4j.MDC;

public final class Slf4jMDCLogConfigurator implements LogDiagnosticsConfigurator {
   public void configureContext(Map<String, String> diagCtx) {
      if (diagCtx != null) {
         Iterator i$ = diagCtx.keySet().iterator();

         while(i$.hasNext()) {
            String key = (String)i$.next();
            MDC.put(key, (String)diagCtx.get(key));
         }

      }
   }

   public void cleanUpContext() {
      MDC.clear();
   }

   public void cleanUpContext(Collection<String> keys) {
      Validate.notNull(keys);
      Iterator i$ = keys.iterator();

      while(i$.hasNext()) {
         String k = (String)i$.next();
         MDC.remove(k);
      }

   }

   public Map<String, String> getContext() {
      Map ctx = MDC.getCopyOfContextMap();
      if (ctx == null) {
         return Collections.emptyMap();
      } else {
         Map<String, String> result = new HashMap(ctx);
         return result;
      }
   }
}
