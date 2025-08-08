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

public class NetworkStub extends Stub implements Network {
   public NetworkStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vcenter.inventory.network"), config);
   }

   public NetworkStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Map<String, NetworkTypes.Info> find(List<String> networks) {
      return this.find(networks, (InvocationConfig)null);
   }

   public Map<String, NetworkTypes.Info> find(List<String> networks, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NetworkDefinitions.__findInput, this.converter);
      strBuilder.addStructField("networks", networks);
      Map<String, NetworkTypes.Info> result = null;
      result = (Map)this.invokeMethod(new MethodIdentifier(this.ifaceId, "find"), strBuilder, NetworkDefinitions.__findInput, NetworkDefinitions.__findOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void find(List<String> networks, AsyncCallback<Map<String, NetworkTypes.Info>> asyncCallback) {
      this.find(networks, asyncCallback, (InvocationConfig)null);
   }

   public void find(List<String> networks, AsyncCallback<Map<String, NetworkTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(NetworkDefinitions.__findInput, this.converter);
      strBuilder.addStructField("networks", networks);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "find"), strBuilder, NetworkDefinitions.__findInput, NetworkDefinitions.__findOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}
