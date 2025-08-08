package com.vmware.vcenter.system_config;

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

public class DeploymentTypeStub extends Stub implements DeploymentType {
   public DeploymentTypeStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.system_config.deployment_type"), config);
   }

   public DeploymentTypeStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public DeploymentTypeTypes.Info get() {
      return this.get((InvocationConfig)null);
   }

   public DeploymentTypeTypes.Info get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DeploymentTypeDefinitions.__getInput, this.converter);
      DeploymentTypeTypes.Info result = null;
      result = (DeploymentTypeTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, DeploymentTypeDefinitions.__getInput, DeploymentTypeDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
      return result;
   }

   public void get(AsyncCallback<DeploymentTypeTypes.Info> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<DeploymentTypeTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DeploymentTypeDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, DeploymentTypeDefinitions.__getInput, DeploymentTypeDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void reconfigure(DeploymentTypeTypes.ReconfigureSpec spec) {
      this.reconfigure(spec, (InvocationConfig)null);
   }

   public void reconfigure(DeploymentTypeTypes.ReconfigureSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DeploymentTypeDefinitions.__reconfigureInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "reconfigure"), strBuilder, DeploymentTypeDefinitions.__reconfigureInput, DeploymentTypeDefinitions.__reconfigureOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void reconfigure(DeploymentTypeTypes.ReconfigureSpec spec, AsyncCallback<Void> asyncCallback) {
      this.reconfigure(spec, asyncCallback, (InvocationConfig)null);
   }

   public void reconfigure(DeploymentTypeTypes.ReconfigureSpec spec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DeploymentTypeDefinitions.__reconfigureInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "reconfigure"), strBuilder, DeploymentTypeDefinitions.__reconfigureInput, DeploymentTypeDefinitions.__reconfigureOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }
}
