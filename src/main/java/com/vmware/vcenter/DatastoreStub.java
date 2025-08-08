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
import java.util.List;

public class DatastoreStub extends Stub implements Datastore {
   public DatastoreStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.datastore"), config);
   }

   public DatastoreStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public DatastoreTypes.Info get(String datastore) {
      return this.get(datastore, (InvocationConfig)null);
   }

   public DatastoreTypes.Info get(String datastore, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DatastoreDefinitions.__getInput, this.converter);
      strBuilder.addStructField("datastore", datastore);
      DatastoreTypes.Info result = null;
      result = (DatastoreTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, DatastoreDefinitions.__getInput, DatastoreDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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
      }), invocationConfig);
      return result;
   }

   public void get(String datastore, AsyncCallback<DatastoreTypes.Info> asyncCallback) {
      this.get(datastore, asyncCallback, (InvocationConfig)null);
   }

   public void get(String datastore, AsyncCallback<DatastoreTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DatastoreDefinitions.__getInput, this.converter);
      strBuilder.addStructField("datastore", datastore);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, DatastoreDefinitions.__getInput, DatastoreDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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
      }), invocationConfig, asyncCallback);
   }

   public List<DatastoreTypes.Summary> list(DatastoreTypes.FilterSpec filter) {
      return this.list(filter, (InvocationConfig)null);
   }

   public List<DatastoreTypes.Summary> list(DatastoreTypes.FilterSpec filter, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DatastoreDefinitions.__listInput, this.converter);
      strBuilder.addStructField("filter", filter);
      List<DatastoreTypes.Summary> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, DatastoreDefinitions.__listInput, DatastoreDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unableToAllocateResource;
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

   public void list(DatastoreTypes.FilterSpec filter, AsyncCallback<List<DatastoreTypes.Summary>> asyncCallback) {
      this.list(filter, asyncCallback, (InvocationConfig)null);
   }

   public void list(DatastoreTypes.FilterSpec filter, AsyncCallback<List<DatastoreTypes.Summary>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DatastoreDefinitions.__listInput, this.converter);
      strBuilder.addStructField("filter", filter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, DatastoreDefinitions.__listInput, DatastoreDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unableToAllocateResource;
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
