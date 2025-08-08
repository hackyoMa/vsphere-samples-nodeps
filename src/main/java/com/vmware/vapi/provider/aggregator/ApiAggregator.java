package com.vmware.vapi.provider.aggregator;

import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.AsyncHandle;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.diagnostics.LogDiagnosticUtil;
import com.vmware.vapi.diagnostics.LogDiagnosticsConfigurator;
import com.vmware.vapi.diagnostics.Slf4jMDCLogConfigurator;
import com.vmware.vapi.internal.provider.introspection.IntrospectionFilter;
import java.util.Collection;
import java.util.Map;
import org.apache.commons.lang.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApiAggregator implements ApiProvider {
   static final Logger logger = LoggerFactory.getLogger(ApiAggregator.class);
   public static final String AGGREGATOR_DEFAULT_NAME = "ApiAggregator";
   private final LogDiagnosticsConfigurator logDiag;
   private final ApiProvider impl;

   public ApiAggregator(String name, Map<String, ApiProvider> ifaceMap) {
      this(name, ifaceMap, true);
   }

   public ApiAggregator(String name, Map<String, ApiProvider> ifaceMap, boolean deployIntrospectionServices) {
      this.logDiag = new Slf4jMDCLogConfigurator();
      Validate.notNull(ifaceMap);
      Validate.noNullElements((Collection)ifaceMap.keySet());
      Validate.noNullElements(ifaceMap.values());
      ProviderAggregation core = new ProviderAggregation(getAggregatorName(name), ifaceMap);
      Object provider;
      if (deployIntrospectionServices) {
         provider = new IntrospectionFilter(core, core, ProviderAggregation.AGGREGATOR_ERROR_DEFS);
      } else {
         provider = core;
      }

      this.impl = (ApiProvider)provider;
   }

   private static String getAggregatorName(String name) {
      if (name != null && !name.trim().isEmpty()) {
         name = name.trim();
      } else {
         name = "ApiAggregator";
      }

      return name;
   }

   public void invoke(String serviceId, String operationId, DataValue input, ExecutionContext ctx, AsyncHandle<MethodResult> asyncHandle) {
      try {
         this.logDiag.configureContext(LogDiagnosticUtil.getDiagnosticContext(ctx));
         this.impl.invoke(serviceId, operationId, input, ctx, asyncHandle);
      } catch (RuntimeException var10) {
         logger.error((String)"Exception thrown in invokeMethod", (Throwable)var10);
         asyncHandle.setError(var10);
      } finally {
         this.logDiag.cleanUpContext(LogDiagnosticUtil.getDiagnosticKeys());
      }

   }
}
