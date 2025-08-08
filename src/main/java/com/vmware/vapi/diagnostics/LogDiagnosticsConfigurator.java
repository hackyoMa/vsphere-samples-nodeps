package com.vmware.vapi.diagnostics;

import java.util.Collection;
import java.util.Map;

public interface LogDiagnosticsConfigurator {
   void configureContext(Map<String, String> var1);

   void cleanUpContext();

   void cleanUpContext(Collection<String> var1);

   Map<String, String> getContext();
}
