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

public class LocalLibraryStub extends Stub implements LocalLibrary {
   public LocalLibraryStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.content.local_library"), config);
   }

   public LocalLibraryStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public String create(String clientToken, LibraryModel createSpec) {
      return this.create(clientToken, createSpec, (InvocationConfig)null);
   }

   public String create(String clientToken, LibraryModel createSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalLibraryDefinitions.__createInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("create_spec", createSpec);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, LocalLibraryDefinitions.__createInput, LocalLibraryDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }), invocationConfig);
      return result;
   }

   public void create(String clientToken, LibraryModel createSpec, AsyncCallback<String> asyncCallback) {
      this.create(clientToken, createSpec, asyncCallback, (InvocationConfig)null);
   }

   public void create(String clientToken, LibraryModel createSpec, AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalLibraryDefinitions.__createInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("create_spec", createSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, LocalLibraryDefinitions.__createInput, LocalLibraryDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unsupported;
         }
      }), invocationConfig, asyncCallback);
   }

   public void delete(String libraryId) {
      this.delete(libraryId, (InvocationConfig)null);
   }

   public void delete(String libraryId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalLibraryDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, LocalLibraryDefinitions.__deleteInput, LocalLibraryDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
   }

   public void delete(String libraryId, AsyncCallback<Void> asyncCallback) {
      this.delete(libraryId, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String libraryId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalLibraryDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, LocalLibraryDefinitions.__deleteInput, LocalLibraryDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public LibraryModel get(String libraryId) {
      return this.get(libraryId, (InvocationConfig)null);
   }

   public LibraryModel get(String libraryId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalLibraryDefinitions.__getInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      LibraryModel result = null;
      result = (LibraryModel)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, LocalLibraryDefinitions.__getInput, LocalLibraryDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String libraryId, AsyncCallback<LibraryModel> asyncCallback) {
      this.get(libraryId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String libraryId, AsyncCallback<LibraryModel> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalLibraryDefinitions.__getInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, LocalLibraryDefinitions.__getInput, LocalLibraryDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<String> list() {
      return this.list((InvocationConfig)null);
   }

   public List<String> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalLibraryDefinitions.__listInput, this.converter);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, LocalLibraryDefinitions.__listInput, LocalLibraryDefinitions.__listOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<String>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalLibraryDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, LocalLibraryDefinitions.__listInput, LocalLibraryDefinitions.__listOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public void update(String libraryId, LibraryModel updateSpec) {
      this.update(libraryId, updateSpec, (InvocationConfig)null);
   }

   public void update(String libraryId, LibraryModel updateSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalLibraryDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      strBuilder.addStructField("update_spec", updateSpec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, LocalLibraryDefinitions.__updateInput, LocalLibraryDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.concurrentChange;
         }
      }), invocationConfig);
   }

   public void update(String libraryId, LibraryModel updateSpec, AsyncCallback<Void> asyncCallback) {
      this.update(libraryId, updateSpec, asyncCallback, (InvocationConfig)null);
   }

   public void update(String libraryId, LibraryModel updateSpec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(LocalLibraryDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      strBuilder.addStructField("update_spec", updateSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, LocalLibraryDefinitions.__updateInput, LocalLibraryDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceBusy;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.concurrentChange;
         }
      }), invocationConfig, asyncCallback);
   }
}
