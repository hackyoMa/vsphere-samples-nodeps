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
import com.vmware.vcenter.deployment.RemotePscSpec;
import java.util.Arrays;

public class PscRegistrationStub extends Stub implements PscRegistration {
   public PscRegistrationStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.system_config.psc_registration"), config);
   }

   public PscRegistrationStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public PscRegistrationTypes.Info get() {
      return this.get((InvocationConfig)null);
   }

   public PscRegistrationTypes.Info get(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PscRegistrationDefinitions.__getInput, this.converter);
      PscRegistrationTypes.Info result = null;
      result = (PscRegistrationTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, PscRegistrationDefinitions.__getInput, PscRegistrationDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(AsyncCallback<PscRegistrationTypes.Info> asyncCallback) {
      this.get(asyncCallback, (InvocationConfig)null);
   }

   public void get(AsyncCallback<PscRegistrationTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PscRegistrationDefinitions.__getInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, PscRegistrationDefinitions.__getInput, PscRegistrationDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void repoint(RemotePscSpec spec) {
      this.repoint(spec, (InvocationConfig)null);
   }

   public void repoint(RemotePscSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PscRegistrationDefinitions.__repointInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "repoint"), strBuilder, PscRegistrationDefinitions.__repointInput, PscRegistrationDefinitions.__repointOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void repoint(RemotePscSpec spec, AsyncCallback<Void> asyncCallback) {
      this.repoint(spec, asyncCallback, (InvocationConfig)null);
   }

   public void repoint(RemotePscSpec spec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PscRegistrationDefinitions.__repointInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "repoint"), strBuilder, PscRegistrationDefinitions.__repointInput, PscRegistrationDefinitions.__repointOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }
}
