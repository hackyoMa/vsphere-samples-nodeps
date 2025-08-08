package com.vmware.vapi.bindings;

import com.vmware.vapi.bindings.client.RetryPolicy;
import com.vmware.vapi.bindings.type.ErrorType;
import com.vmware.vapi.core.ExecutionContext;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang.Validate;

public final class StubConfiguration extends StubConfigurationBase {
   private ExecutionContext.SecurityContext securityContext;
   private Set<ErrorType> registeredErrorTypes = new HashSet();
   private RetryPolicy retryPolicy = null;

   public StubConfiguration() {
   }

   public StubConfiguration(ExecutionContext.SecurityContext securityContext) {
      this.securityContext = securityContext;
   }

   public void setSecurityContext(ExecutionContext.SecurityContext context) {
      this.securityContext = context;
   }

   public ExecutionContext.SecurityContext getSecurityContext() {
      return this.securityContext;
   }

   public void registerErrorTypes(List<ErrorType> errors) {
      Validate.noNullElements((Collection)errors);
      this.registeredErrorTypes.addAll(errors);
   }

   public Set<ErrorType> getErrorTypes() {
      return this.registeredErrorTypes;
   }

   public void setRetryPolicy(RetryPolicy retryPolicy) {
      this.retryPolicy = retryPolicy;
   }

   public RetryPolicy getRetryPolicy() {
      return this.retryPolicy;
   }
}
