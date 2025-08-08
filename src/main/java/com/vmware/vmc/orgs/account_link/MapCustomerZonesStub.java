package com.vmware.vmc.orgs.account_link;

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
import com.vmware.vmc.model.MapZonesRequest;
import com.vmware.vmc.model.Task;
import java.util.Arrays;

public class MapCustomerZonesStub extends Stub implements MapCustomerZones {
   public MapCustomerZonesStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.vmc.orgs.account_link.map_customer_zones"), config);
   }

   public MapCustomerZonesStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public Task post(String org, MapZonesRequest mapZonesRequest) {
      return this.post(org, mapZonesRequest, (InvocationConfig)null);
   }

   public Task post(String org, MapZonesRequest mapZonesRequest, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(MapCustomerZonesDefinitions.__postInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("map_zones_request", mapZonesRequest);
      Task result = null;
      result = (Task)this.invokeMethod(new MethodIdentifier(this.ifaceId, "post"), strBuilder, MapCustomerZonesDefinitions.__postInput, MapCustomerZonesDefinitions.__postOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig);
      return result;
   }

   public void post(String org, MapZonesRequest mapZonesRequest, AsyncCallback<Task> asyncCallback) {
      this.post(org, mapZonesRequest, asyncCallback, (InvocationConfig)null);
   }

   public void post(String org, MapZonesRequest mapZonesRequest, AsyncCallback<Task> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(MapCustomerZonesDefinitions.__postInput, this.converter);
      strBuilder.addStructField("org", org);
      strBuilder.addStructField("map_zones_request", mapZonesRequest);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "post"), strBuilder, MapCustomerZonesDefinitions.__postInput, MapCustomerZonesDefinitions.__postOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthenticated;
         }
      }), invocationConfig, asyncCallback);
   }
}
