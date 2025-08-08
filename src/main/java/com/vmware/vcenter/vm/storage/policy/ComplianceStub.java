package com.vmware.vcenter.vm.storage.policy;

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

public class ComplianceStub extends Stub implements Compliance {
   public ComplianceStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.vm.storage.policy.compliance"), config);
   }

   public ComplianceStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public ComplianceTypes.Info get(String vm) {
      return this.get(vm, (InvocationConfig)null);
   }

   public ComplianceTypes.Info get(String vm, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ComplianceDefinitions.__getInput, this.converter);
      strBuilder.addStructField("vm", vm);
      ComplianceTypes.Info result = null;
      result = (ComplianceTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ComplianceDefinitions.__getInput, ComplianceDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String vm, AsyncCallback<ComplianceTypes.Info> asyncCallback) {
      this.get(vm, asyncCallback, (InvocationConfig)null);
   }

   public void get(String vm, AsyncCallback<ComplianceTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ComplianceDefinitions.__getInput, this.converter);
      strBuilder.addStructField("vm", vm);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ComplianceDefinitions.__getInput, ComplianceDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public ComplianceTypes.Info check(String vm, ComplianceTypes.CheckSpec checkSpec) {
      return this.check(vm, checkSpec, (InvocationConfig)null);
   }

   public ComplianceTypes.Info check(String vm, ComplianceTypes.CheckSpec checkSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ComplianceDefinitions.__checkInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("check_spec", checkSpec);
      ComplianceTypes.Info result = null;
      result = (ComplianceTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "check"), strBuilder, ComplianceDefinitions.__checkInput, ComplianceDefinitions.__checkOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void check(String vm, ComplianceTypes.CheckSpec checkSpec, AsyncCallback<ComplianceTypes.Info> asyncCallback) {
      this.check(vm, checkSpec, asyncCallback, (InvocationConfig)null);
   }

   public void check(String vm, ComplianceTypes.CheckSpec checkSpec, AsyncCallback<ComplianceTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ComplianceDefinitions.__checkInput, this.converter);
      strBuilder.addStructField("vm", vm);
      strBuilder.addStructField("check_spec", checkSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "check"), strBuilder, ComplianceDefinitions.__checkInput, ComplianceDefinitions.__checkOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.serviceUnavailable;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }
}
