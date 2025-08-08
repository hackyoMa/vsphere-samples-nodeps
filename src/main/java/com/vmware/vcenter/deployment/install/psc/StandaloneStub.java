package com.vmware.vcenter.deployment.install.psc;

import com.vmware.vapi.bindings.StubConfigurationBase;
import com.vmware.vapi.bindings.client.AsyncCallback;
import com.vmware.vapi.bindings.client.InvocationConfig;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.core.ApiProvider;
import com.vmware.vapi.core.InterfaceIdentifier;
import com.vmware.vapi.core.MethodIdentifier;
import com.vmware.vapi.internal.bindings.StructValueBuilder;
import com.vmware.vapi.internal.bindings.Stub;
import com.vmware.vapi.internal.bindings.TypeConverter;
import com.vmware.vcenter.deployment.CheckInfo;
import com.vmware.vcenter.deployment.StandalonePscSpec;
import java.util.Arrays;

public class StandaloneStub extends Stub implements Standalone {
   public StandaloneStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.deployment.install.psc.standalone"), config);
   }

   public StandaloneStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public CheckInfo check(StandalonePscSpec spec) {
      return this.check(spec, (InvocationConfig)null);
   }

   public CheckInfo check(StandalonePscSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(StandaloneDefinitions.__checkInput, this.converter);
      strBuilder.addStructField("spec", spec);
      CheckInfo result = null;
      result = (CheckInfo)this.invokeMethod(new MethodIdentifier(this.ifaceId, "check"), strBuilder, StandaloneDefinitions.__checkInput, StandaloneDefinitions.__checkOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
      return result;
   }

   public void check(StandalonePscSpec spec, AsyncCallback<CheckInfo> asyncCallback) {
      this.check(spec, asyncCallback, (InvocationConfig)null);
   }

   public void check(StandalonePscSpec spec, AsyncCallback<CheckInfo> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(StandaloneDefinitions.__checkInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "check"), strBuilder, StandaloneDefinitions.__checkInput, StandaloneDefinitions.__checkOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }
}
