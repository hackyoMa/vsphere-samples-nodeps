package com.vmware.vcenter.deployment;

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

public class UpgradeStub extends Stub implements Upgrade {
   public UpgradeStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.deployment.upgrade"), config);
   }

   public UpgradeStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public UpgradeTypes.UpgradeSpec get() {
      return this.get((InvocationConfig)null);
   }

   public UpgradeTypes.UpgradeSpec get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpgradeDefinitions.__getInput, this.converter);
      UpgradeTypes.UpgradeSpec result = null;
      result = (UpgradeTypes.UpgradeSpec)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, UpgradeDefinitions.__getInput, UpgradeDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(AsyncCallback<UpgradeTypes.UpgradeSpec> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<UpgradeTypes.UpgradeSpec> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpgradeDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, UpgradeDefinitions.__getInput, UpgradeDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public CheckInfo check(UpgradeTypes.UpgradeSpec spec) {
      return this.check(spec, (InvocationConfig)null);
   }

   public CheckInfo check(UpgradeTypes.UpgradeSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpgradeDefinitions.__checkInput, this.converter);
      strBuilder.addStructField("spec", spec);
      CheckInfo result = null;
      result = (CheckInfo)this.invokeMethod(new MethodIdentifier(this.ifaceId, "check"), strBuilder, UpgradeDefinitions.__checkInput, UpgradeDefinitions.__checkOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void check(UpgradeTypes.UpgradeSpec spec, AsyncCallback<CheckInfo> asyncCallback) {
      this.check(spec, asyncCallback, (InvocationConfig)null);
   }

   public void check(UpgradeTypes.UpgradeSpec spec, AsyncCallback<CheckInfo> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpgradeDefinitions.__checkInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "check"), strBuilder, UpgradeDefinitions.__checkInput, UpgradeDefinitions.__checkOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void start(UpgradeTypes.UpgradeSpec spec) {
      this.start(spec, (InvocationConfig)null);
   }

   public void start(UpgradeTypes.UpgradeSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpgradeDefinitions.__startInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "start"), strBuilder, UpgradeDefinitions.__startInput, UpgradeDefinitions.__startOutput, Arrays.asList(new TypeReference<StructType>() {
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
   }

   public void start(UpgradeTypes.UpgradeSpec spec, AsyncCallback<Void> asyncCallback) {
      this.start(spec, asyncCallback, (InvocationConfig)null);
   }

   public void start(UpgradeTypes.UpgradeSpec spec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpgradeDefinitions.__startInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "start"), strBuilder, UpgradeDefinitions.__startInput, UpgradeDefinitions.__startOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void cancel() {
      this.cancel((InvocationConfig)null);
   }

   public void cancel(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpgradeDefinitions.__cancelInput, this.converter);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, UpgradeDefinitions.__cancelInput, UpgradeDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void cancel(AsyncCallback<Void> asyncCallback) {
      this.cancel(asyncCallback, (InvocationConfig)null);
   }

   public void cancel(AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(UpgradeDefinitions.__cancelInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "cancel"), strBuilder, UpgradeDefinitions.__cancelInput, UpgradeDefinitions.__cancelOutput, Arrays.asList(new TypeReference<StructType>() {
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
