package com.vmware.appliance.system;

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

public class StorageStub extends Stub implements Storage {
   public StorageStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.appliance.system.storage"), config);
   }

   public StorageStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<StorageTypes.StorageMapping> list() {
      return this.list((InvocationConfig)null);
   }

   public List<StorageTypes.StorageMapping> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(StorageDefinitions.__listInput, this.converter);
      List<StorageTypes.StorageMapping> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, StorageDefinitions.__listInput, StorageDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<StorageTypes.StorageMapping>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<StorageTypes.StorageMapping>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(StorageDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, StorageDefinitions.__listInput, StorageDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public void resize() {
      this.resize((InvocationConfig)null);
   }

   public void resize(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(StorageDefinitions.__resizeInput, this.converter);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "resize"), strBuilder, StorageDefinitions.__resizeInput, StorageDefinitions.__resizeOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
   }

   public void resize(AsyncCallback<Void> asyncCallback) {
      this.resize(asyncCallback, (InvocationConfig)null);
   }

   public void resize(AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(StorageDefinitions.__resizeInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "resize"), strBuilder, StorageDefinitions.__resizeInput, StorageDefinitions.__resizeOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }

   public Map<String, StorageTypes.StorageChange> resizeEx() {
      return this.resizeEx((InvocationConfig)null);
   }

   public Map<String, StorageTypes.StorageChange> resizeEx(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(StorageDefinitions.__resizeExInput, this.converter);
      Map<String, StorageTypes.StorageChange> result = null;
      result = (Map)this.invokeMethod(new MethodIdentifier(this.ifaceId, "resize_ex"), strBuilder, StorageDefinitions.__resizeExInput, StorageDefinitions.__resizeExOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig);
      return result;
   }

   public void resizeEx(AsyncCallback<Map<String, StorageTypes.StorageChange>> asyncCallback) {
      this.resizeEx(asyncCallback, (InvocationConfig)null);
   }

   public void resizeEx(AsyncCallback<Map<String, StorageTypes.StorageChange>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(StorageDefinitions.__resizeExInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "resize_ex"), strBuilder, StorageDefinitions.__resizeExInput, StorageDefinitions.__resizeExOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      }), invocationConfig, asyncCallback);
   }
}
