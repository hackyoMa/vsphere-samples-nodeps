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
import com.vmware.vcenter.deployment.ReplicatedPscSpec;
import java.util.Arrays;

public class ReplicatedStub extends Stub implements Replicated {
   public ReplicatedStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.deployment.install.psc.replicated"), config);
   }

   public ReplicatedStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public CheckInfo check(ReplicatedPscSpec spec) {
      return this.check(spec, (InvocationConfig)null);
   }

   public CheckInfo check(ReplicatedPscSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ReplicatedDefinitions.__checkInput, this.converter);
      strBuilder.addStructField("spec", spec);
      CheckInfo result = null;
      result = (CheckInfo)this.invokeMethod(new MethodIdentifier(this.ifaceId, "check"), strBuilder, ReplicatedDefinitions.__checkInput, ReplicatedDefinitions.__checkOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void check(ReplicatedPscSpec spec, AsyncCallback<CheckInfo> asyncCallback) {
      this.check(spec, asyncCallback, (InvocationConfig)null);
   }

   public void check(ReplicatedPscSpec spec, AsyncCallback<CheckInfo> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ReplicatedDefinitions.__checkInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "check"), strBuilder, ReplicatedDefinitions.__checkInput, ReplicatedDefinitions.__checkOutput, Arrays.asList(new TypeReference<StructType>() {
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
