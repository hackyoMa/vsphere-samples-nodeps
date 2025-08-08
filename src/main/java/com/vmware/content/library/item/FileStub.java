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

public class FileStub extends Stub implements File {
   public FileStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.content.library.item.file"), config);
   }

   public FileStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public FileTypes.Info get(String libraryItemId, String name) {
      return this.get(libraryItemId, name, (InvocationConfig)null);
   }

   public FileTypes.Info get(String libraryItemId, String name, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__getInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      strBuilder.addStructField("name", name);
      FileTypes.Info result = null;
      result = (FileTypes.Info)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, FileDefinitions.__getInput, FileDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String libraryItemId, String name, AsyncCallback<FileTypes.Info> asyncCallback) {
      this.get(libraryItemId, name, asyncCallback, (InvocationConfig)null);
   }

   public void get(String libraryItemId, String name, AsyncCallback<FileTypes.Info> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__getInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      strBuilder.addStructField("name", name);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, FileDefinitions.__getInput, FileDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<FileTypes.Info> list(String libraryItemId) {
      return this.list(libraryItemId, (InvocationConfig)null);
   }

   public List<FileTypes.Info> list(String libraryItemId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__listInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      List<FileTypes.Info> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, FileDefinitions.__listInput, FileDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void list(String libraryItemId, AsyncCallback<List<FileTypes.Info>> asyncCallback) {
      this.list(libraryItemId, asyncCallback, (InvocationConfig)null);
   }

   public void list(String libraryItemId, AsyncCallback<List<FileTypes.Info>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(FileDefinitions.__listInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, FileDefinitions.__listInput, FileDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }
}
