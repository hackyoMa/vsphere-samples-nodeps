package com.vmware.vapi.internal.provider.introspection;

import com.vmware.vapi.core.MethodDefinition;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.data.DataDefinition;
import com.vmware.vapi.data.ErrorDefinition;
import com.vmware.vapi.provider.ApiMethod;
import com.vmware.vapi.provider.introspection.ApiIntrospection;
import java.util.Set;
import org.apache.commons.lang.Validate;

abstract class ApiIntrospectionMethodBase implements ApiMethod {
   private final MethodDefinition methodDef;
   protected final ApiIntrospection introspection;

   protected ApiIntrospectionMethodBase(MethodIdentifier methodId, DataDefinition inputDef, DataDefinition outputDef, Set<ErrorDefinition> errorDefs, ApiIntrospection introspection) {
      Validate.notNull(methodId);
      Validate.notNull(inputDef);
      Validate.notNull(outputDef);
      Validate.notNull(introspection);
      this.methodDef = new MethodDefinition(methodId, inputDef, outputDef, errorDefs);
      this.introspection = introspection;
   }

   public MethodIdentifier getIdentifier() {
      return this.methodDef.getIdentifier();
   }

   public MethodDefinition getDefinition() {
      return this.methodDef;
   }

   public DataDefinition getInputDefinition() {
      return this.methodDef.getInputDefinition();
   }

   public DataDefinition getOutputDefinition() {
      return this.methodDef.getOutputDefinition();
   }
}
