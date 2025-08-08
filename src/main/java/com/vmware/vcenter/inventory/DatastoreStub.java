package com.vmware.vcenter.inventory;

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
import java.util.Map;

public class DatastoreStub extends Stub implements Datastore {
   public DatastoreStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.inventory.datastore"), config);
   }

   public DatastoreStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Map<String, DatastoreTypes.Info> find(List<String> datastores) {
      return this.find(datastores, (InvocationConfig)null);
   }

   public Map<String, DatastoreTypes.Info> find(List<String> datastores, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DatastoreDefinitions.__findInput, this.converter);
      strBuilder.addStructField("datastores", datastores);
      Map<String, DatastoreTypes.Info> result = null;
      result = (Map)this.invokeMethod(new MethodIdentifier(this.ifaceId, "find"), strBuilder, DatastoreDefinitions.__findInput, DatastoreDefinitions.__findOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void find(List<String> datastores, AsyncCallback<Map<String, DatastoreTypes.Info>> asyncCallback) {
      this.find(datastores, asyncCallback, (InvocationConfig)null);
   }

   public void find(List<String> datastores, AsyncCallback<Map<String, DatastoreTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(DatastoreDefinitions.__findInput, this.converter);
      strBuilder.addStructField("datastores", datastores);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "find"), strBuilder, DatastoreDefinitions.__findInput, DatastoreDefinitions.__findOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}
