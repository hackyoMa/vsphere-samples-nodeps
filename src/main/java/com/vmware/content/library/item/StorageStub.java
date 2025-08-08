package com.vmware.content.library.item;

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

public class StorageStub extends Stub implements Storage {
   public StorageStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.content.library.item.storage"), config);
   }

   public StorageStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public List<StorageTypes.Info> get(String libraryItemId, String fileName) {
      return this.get(libraryItemId, fileName, (InvocationConfig)null);
   }

   public List<StorageTypes.Info> get(String libraryItemId, String fileName, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(StorageDefinitions.__getInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      strBuilder.addStructField("file_name", fileName);
      List<StorageTypes.Info> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, StorageDefinitions.__getInput, StorageDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String libraryItemId, String fileName, AsyncCallback<List<StorageTypes.Info>> asyncCallback) {
      this.get(libraryItemId, fileName, asyncCallback, (InvocationConfig)null);
   }

   public void get(String libraryItemId, String fileName, AsyncCallback<List<StorageTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(StorageDefinitions.__getInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      strBuilder.addStructField("file_name", fileName);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, StorageDefinitions.__getInput, StorageDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<StorageTypes.Info> list(String libraryItemId) {
      return this.list(libraryItemId, (InvocationConfig)null);
   }

   public List<StorageTypes.Info> list(String libraryItemId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(StorageDefinitions.__listInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      List<StorageTypes.Info> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, StorageDefinitions.__listInput, StorageDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void list(String libraryItemId, AsyncCallback<List<StorageTypes.Info>> asyncCallback) {
      this.list(libraryItemId, asyncCallback, (InvocationConfig)null);
   }

   public void list(String libraryItemId, AsyncCallback<List<StorageTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(StorageDefinitions.__listInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, StorageDefinitions.__listInput, StorageDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}
