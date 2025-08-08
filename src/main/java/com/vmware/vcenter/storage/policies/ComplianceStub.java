package com.vmware.vcenter.storage.policies;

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
import java.util.List;

public class ComplianceStub extends Stub implements Compliance {
   public ComplianceStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.storage.policies.compliance"), config);
   }

   public ComplianceStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<ComplianceTypes.Summary> list(ComplianceTypes.FilterSpec filter) {
      return this.list(filter, (InvocationConfig)null);
   }

   public List<ComplianceTypes.Summary> list(ComplianceTypes.FilterSpec filter, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ComplianceDefinitions.__listInput, this.converter);
      strBuilder.addStructField("filter", filter);
      List<ComplianceTypes.Summary> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ComplianceDefinitions.__listInput, ComplianceDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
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

   public void list(ComplianceTypes.FilterSpec filter, AsyncCallback<List<ComplianceTypes.Summary>> asyncCallback) {
      this.list(filter, asyncCallback, (InvocationConfig)null);
   }

   public void list(ComplianceTypes.FilterSpec filter, AsyncCallback<List<ComplianceTypes.Summary>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ComplianceDefinitions.__listInput, this.converter);
      strBuilder.addStructField("filter", filter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ComplianceDefinitions.__listInput, ComplianceDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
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
