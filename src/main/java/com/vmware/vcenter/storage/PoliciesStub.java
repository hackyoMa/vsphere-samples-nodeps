package com.vmware.vcenter.storage;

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
import java.util.Set;

public class PoliciesStub extends Stub implements Policies {
   public PoliciesStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.storage.policies"), config);
   }

   public PoliciesStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<PoliciesTypes.Summary> list(PoliciesTypes.FilterSpec filter) {
      return this.list(filter, (InvocationConfig)null);
   }

   public List<PoliciesTypes.Summary> list(PoliciesTypes.FilterSpec filter, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PoliciesDefinitions.__listInput, this.converter);
      strBuilder.addStructField("filter", filter);
      List<PoliciesTypes.Summary> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, PoliciesDefinitions.__listInput, PoliciesDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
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
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unableToAllocateResource;
         }
      }), invocationConfig);
      return result;
   }

   public void list(PoliciesTypes.FilterSpec filter, AsyncCallback<List<PoliciesTypes.Summary>> asyncCallback) {
      this.list(filter, asyncCallback, (InvocationConfig)null);
   }

   public void list(PoliciesTypes.FilterSpec filter, AsyncCallback<List<PoliciesTypes.Summary>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PoliciesDefinitions.__listInput, this.converter);
      strBuilder.addStructField("filter", filter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, PoliciesDefinitions.__listInput, PoliciesDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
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
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unableToAllocateResource;
         }
      }), invocationConfig, asyncCallback);
   }

   public PoliciesTypes.CompatibilityInfo checkCompatibility(String policy, Set<String> datastores) {
      return this.checkCompatibility(policy, datastores, (InvocationConfig)null);
   }

   public PoliciesTypes.CompatibilityInfo checkCompatibility(String policy, Set<String> datastores, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PoliciesDefinitions.__checkCompatibilityInput, this.converter);
      strBuilder.addStructField("policy", policy);
      strBuilder.addStructField("datastores", datastores);
      PoliciesTypes.CompatibilityInfo result = null;
      result = (PoliciesTypes.CompatibilityInfo)this.invokeMethod(new MethodIdentifier(this.ifaceId, "check_compatibility"), strBuilder, PoliciesDefinitions.__checkCompatibilityInput, PoliciesDefinitions.__checkCompatibilityOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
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
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unableToAllocateResource;
         }
      }), invocationConfig);
      return result;
   }

   public void checkCompatibility(String policy, Set<String> datastores, AsyncCallback<PoliciesTypes.CompatibilityInfo> asyncCallback) {
      this.checkCompatibility(policy, datastores, asyncCallback, (InvocationConfig)null);
   }

   public void checkCompatibility(String policy, Set<String> datastores, AsyncCallback<PoliciesTypes.CompatibilityInfo> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(PoliciesDefinitions.__checkCompatibilityInput, this.converter);
      strBuilder.addStructField("policy", policy);
      strBuilder.addStructField("datastores", datastores);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "check_compatibility"), strBuilder, PoliciesDefinitions.__checkCompatibilityInput, PoliciesDefinitions.__checkCompatibilityOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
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
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unableToAllocateResource;
         }
      }), invocationConfig, asyncCallback);
   }
}
