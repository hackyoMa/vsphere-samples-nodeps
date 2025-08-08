package com.vmware.content;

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
import java.util.Collection;
import java.util.List;

public class LibraryStub extends Stub implements Library {
   public LibraryStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.content.library"), config);
   }

   public LibraryStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public LibraryModel get(String libraryId) {
      return this.get(libraryId, (InvocationConfig)null);
   }

   public LibraryModel get(String libraryId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LibraryDefinitions.__getInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      LibraryModel result = null;
      result = (LibraryModel)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, LibraryDefinitions.__getInput, LibraryDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String libraryId, AsyncCallback<LibraryModel> asyncCallback) {
      this.get(libraryId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String libraryId, AsyncCallback<LibraryModel> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LibraryDefinitions.__getInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, LibraryDefinitions.__getInput, LibraryDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<String> list() {
      return this.list((InvocationConfig)null);
   }

   public List<String> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LibraryDefinitions.__listInput, this.converter);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, LibraryDefinitions.__listInput, LibraryDefinitions.__listOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<String>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LibraryDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, LibraryDefinitions.__listInput, LibraryDefinitions.__listOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public List<String> find(LibraryTypes.FindSpec spec) {
      return this.find(spec, (InvocationConfig)null);
   }

   public List<String> find(LibraryTypes.FindSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LibraryDefinitions.__findInput, this.converter);
      strBuilder.addStructField("spec", spec);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "find"), strBuilder, LibraryDefinitions.__findInput, LibraryDefinitions.__findOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }), invocationConfig);
      return result;
   }

   public void find(LibraryTypes.FindSpec spec, AsyncCallback<List<String>> asyncCallback) {
      this.find(spec, asyncCallback, (InvocationConfig)null);
   }

   public void find(LibraryTypes.FindSpec spec, AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LibraryDefinitions.__findInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "find"), strBuilder, LibraryDefinitions.__findInput, LibraryDefinitions.__findOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }), invocationConfig, asyncCallback);
   }

   public void update(String libraryId, LibraryModel updateSpec) {
      this.update(libraryId, updateSpec, (InvocationConfig)null);
   }

   public void update(String libraryId, LibraryModel updateSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LibraryDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      strBuilder.addStructField("update_spec", updateSpec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, LibraryDefinitions.__updateInput, LibraryDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }), invocationConfig);
   }

   public void update(String libraryId, LibraryModel updateSpec, AsyncCallback<Void> asyncCallback) {
      this.update(libraryId, updateSpec, asyncCallback, (InvocationConfig)null);
   }

   public void update(String libraryId, LibraryModel updateSpec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LibraryDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      strBuilder.addStructField("update_spec", updateSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, LibraryDefinitions.__updateInput, LibraryDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }), invocationConfig, asyncCallback);
   }
}
