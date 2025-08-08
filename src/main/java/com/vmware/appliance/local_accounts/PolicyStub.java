package com.vmware.appliance.local_accounts;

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
import java.util.Arrays;

public class PolicyStub extends Stub implements Policy {
   public PolicyStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.local_accounts.policy"), config);
   }

   public PolicyStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public PolicyTypes.Info get() {
      return this.get((InvocationConfig)null);
   }

   public PolicyTypes.Info get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PolicyDefinitions.__getInput, this.converter);
      PolicyTypes.Info result = null;
      result = (PolicyTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, PolicyDefinitions.__getInput, PolicyDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<PolicyTypes.Info> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<PolicyTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PolicyDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, PolicyDefinitions.__getInput, PolicyDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void set(PolicyTypes.Info policy) {
      this.set(policy, (InvocationConfig)null);
   }

   public void set(PolicyTypes.Info policy, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PolicyDefinitions.__setInput, this.converter);
      strBuilder.addStructField("policy", policy);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "set"), strBuilder, PolicyDefinitions.__setInput, PolicyDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void set(PolicyTypes.Info policy, AsyncCallback<Void> asyncCallback) {
      this.set(policy, asyncCallback, (InvocationConfig)null);
   }

   public void set(PolicyTypes.Info policy, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PolicyDefinitions.__setInput, this.converter);
      strBuilder.addStructField("policy", policy);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "set"), strBuilder, PolicyDefinitions.__setInput, PolicyDefinitions.__setOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
