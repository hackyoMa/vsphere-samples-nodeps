package com.vmware.vapi.activation;

import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vapi.bindings.server.AsyncContext;
import com.vmware.vapi.bindings.server.InvocationContext;
import com.vmware.vapi.core.ExecutionContext;
import java.util.Collections;
import java.util.HashMap;
import java.util.UUID;
import org.apache.commons.lang.Validate;

public final class Activations {
   public static final String PROP_NAME_ACTIVATION_ID = "ActivationId";

   private Activations() {
   }

   public static String getActivationId(InvocationConfig invocationConfig) {
      return invocationConfig == null ? null : getActivationId(invocationConfig.getExecutionContext());
   }

   public static <T> String getActivationId(AsyncContext<T> asyncContext) {
      return asyncContext == null ? null : getActivationId(asyncContext.getInvocationContext());
   }

   public static String getActivationId(InvocationContext invocationContext) {
      return invocationContext == null ? null : getActivationId(invocationContext.getExecutionContext());
   }

   public static String getActivationId(ExecutionContext executionContext) {
      return executionContext == null ? null : getActivationId(executionContext.retrieveApplicationData());
   }

   public static String getActivationId(ExecutionContext.ApplicationData applicationData) {
      return applicationData == null ? null : applicationData.getProperty("ActivationId");
   }

   public static String newActivationId() {
      return UUID.randomUUID().toString();
   }

   public static ExecutionContext.ApplicationData setActivationId(ExecutionContext.ApplicationData appData, String activationId) {
      Validate.notNull(activationId);
      HashMap props;
      if (appData != null) {
         props = new HashMap(appData.getAllProperties());
      } else {
         props = new HashMap();
      }

      props.put("ActivationId", activationId);
      return new ExecutionContext.ApplicationData(props);
   }

   public static ExecutionContext.ApplicationData newApplicationData(String activationId) {
      Validate.notNull(activationId);
      return new ExecutionContext.ApplicationData(Collections.singletonMap("ActivationId", activationId));
   }

   public static ExecutionContext.ApplicationData newApplicationData() {
      return newApplicationData(newActivationId());
   }

   public static ExecutionContext setActivationId(ExecutionContext ctx, String activationId) {
      Validate.notNull(activationId);
      ExecutionContext.ApplicationData appData = null;
      ExecutionContext.SecurityContext security = null;
      if (ctx != null) {
         appData = ctx.retrieveApplicationData();
         security = ctx.retrieveSecurityContext();
      }

      return new ExecutionContext(setActivationId(appData, activationId), security);
   }

   public static ExecutionContext newExecutionContext(String activationId) {
      return new ExecutionContext(newApplicationData(activationId), (ExecutionContext.SecurityContext)null);
   }

   public static ExecutionContext newExecutionContext() {
      return newExecutionContext(newActivationId());
   }

   public static InvocationConfig setActivationId(InvocationConfig ctx, String activationId) {
      Validate.notNull(activationId);
      ExecutionContext executionContext = null;
      if (ctx != null) {
         executionContext = ctx.getExecutionContext();
      }

      return new InvocationConfig(setActivationId(executionContext, activationId));
   }

   public static InvocationConfig newInvocationConfig(String activationId) {
      return new InvocationConfig(newExecutionContext(activationId));
   }

   public static InvocationConfig newInvocationConfig() {
      return newInvocationConfig(newActivationId());
   }
}
