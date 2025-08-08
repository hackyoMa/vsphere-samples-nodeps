package com.vmware.vcenter;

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

public class DeploymentStub extends Stub implements Deployment {
   public DeploymentStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.deployment"), config);
   }

   public DeploymentStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public DeploymentTypes.Info get() {
      return this.get((InvocationConfig)null);
   }

   public DeploymentTypes.Info get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DeploymentDefinitions.__getInput, this.converter);
      DeploymentTypes.Info result = null;
      result = (DeploymentTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, DeploymentDefinitions.__getInput, DeploymentDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<DeploymentTypes.Info> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<DeploymentTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DeploymentDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, DeploymentDefinitions.__getInput, DeploymentDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public void rollback() {
      this.rollback((InvocationConfig)null);
   }

   public void rollback(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DeploymentDefinitions.__rollbackInput, this.converter);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "rollback"), strBuilder, DeploymentDefinitions.__rollbackInput, DeploymentDefinitions.__rollbackOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig);
   }

   public void rollback(AsyncCallback<Void> asyncCallback) {
      this.rollback(asyncCallback, (InvocationConfig)null);
   }

   public void rollback(AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DeploymentDefinitions.__rollbackInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "rollback"), strBuilder, DeploymentDefinitions.__rollbackInput, DeploymentDefinitions.__rollbackOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }
}
