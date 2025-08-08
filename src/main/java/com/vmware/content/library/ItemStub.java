package com.vmware.content.library;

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

public class ItemStub extends Stub implements Item {
   public ItemStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.content.library.item"), config);
   }

   public ItemStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public String copy(String clientToken, String sourceLibraryItemId, ItemModel destinationCreateSpec) {
      return this.copy(clientToken, sourceLibraryItemId, destinationCreateSpec, (InvocationConfig)null);
   }

   public String copy(String clientToken, String sourceLibraryItemId, ItemModel destinationCreateSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ItemDefinitions.__copyInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("source_library_item_id", sourceLibraryItemId);
      strBuilder.addStructField("destination_create_spec", destinationCreateSpec);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "copy"), strBuilder, ItemDefinitions.__copyInput, ItemDefinitions.__copyOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
      return result;
   }

   public void copy(String clientToken, String sourceLibraryItemId, ItemModel destinationCreateSpec, AsyncCallback<String> asyncCallback) {
      this.copy(clientToken, sourceLibraryItemId, destinationCreateSpec, asyncCallback, (InvocationConfig)null);
   }

   public void copy(String clientToken, String sourceLibraryItemId, ItemModel destinationCreateSpec, AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ItemDefinitions.__copyInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("source_library_item_id", sourceLibraryItemId);
      strBuilder.addStructField("destination_create_spec", destinationCreateSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "copy"), strBuilder, ItemDefinitions.__copyInput, ItemDefinitions.__copyOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.resourceInaccessible;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public String create(String clientToken, ItemModel createSpec) {
      return this.create(clientToken, createSpec, (InvocationConfig)null);
   }

   public String create(String clientToken, ItemModel createSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ItemDefinitions.__createInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("create_spec", createSpec);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, ItemDefinitions.__createInput, ItemDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
      return result;
   }

   public void create(String clientToken, ItemModel createSpec, AsyncCallback<String> asyncCallback) {
      this.create(clientToken, createSpec, asyncCallback, (InvocationConfig)null);
   }

   public void create(String clientToken, ItemModel createSpec, AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ItemDefinitions.__createInput, this.converter);
      strBuilder.addStructField("client_token", clientToken);
      strBuilder.addStructField("create_spec", createSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, ItemDefinitions.__createInput, ItemDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }

   public void delete(String libraryItemId) {
      this.delete(libraryItemId, (InvocationConfig)null);
   }

   public void delete(String libraryItemId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ItemDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, ItemDefinitions.__deleteInput, ItemDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
   }

   public void delete(String libraryItemId, AsyncCallback<Void> asyncCallback) {
      this.delete(libraryItemId, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String libraryItemId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ItemDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, ItemDefinitions.__deleteInput, ItemDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidElementType;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public ItemModel get(String libraryItemId) {
      return this.get(libraryItemId, (InvocationConfig)null);
   }

   public ItemModel get(String libraryItemId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ItemDefinitions.__getInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      ItemModel result = null;
      result = (ItemModel)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ItemDefinitions.__getInput, ItemDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String libraryItemId, AsyncCallback<ItemModel> asyncCallback) {
      this.get(libraryItemId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String libraryItemId, AsyncCallback<ItemModel> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ItemDefinitions.__getInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, ItemDefinitions.__getInput, ItemDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<String> list(String libraryId) {
      return this.list(libraryId, (InvocationConfig)null);
   }

   public List<String> list(String libraryId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ItemDefinitions.__listInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ItemDefinitions.__listInput, ItemDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig);
      return result;
   }

   public void list(String libraryId, AsyncCallback<List<String>> asyncCallback) {
      this.list(libraryId, asyncCallback, (InvocationConfig)null);
   }

   public void list(String libraryId, AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ItemDefinitions.__listInput, this.converter);
      strBuilder.addStructField("library_id", libraryId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, ItemDefinitions.__listInput, ItemDefinitions.__listOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<String> find(ItemTypes.FindSpec spec) {
      return this.find(spec, (InvocationConfig)null);
   }

   public List<String> find(ItemTypes.FindSpec spec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ItemDefinitions.__findInput, this.converter);
      strBuilder.addStructField("spec", spec);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "find"), strBuilder, ItemDefinitions.__findInput, ItemDefinitions.__findOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }), invocationConfig);
      return result;
   }

   public void find(ItemTypes.FindSpec spec, AsyncCallback<List<String>> asyncCallback) {
      this.find(spec, asyncCallback, (InvocationConfig)null);
   }

   public void find(ItemTypes.FindSpec spec, AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ItemDefinitions.__findInput, this.converter);
      strBuilder.addStructField("spec", spec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "find"), strBuilder, ItemDefinitions.__findInput, ItemDefinitions.__findOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }), invocationConfig, asyncCallback);
   }

   public void update(String libraryItemId, ItemModel updateSpec) {
      this.update(libraryItemId, updateSpec, (InvocationConfig)null);
   }

   public void update(String libraryItemId, ItemModel updateSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ItemDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      strBuilder.addStructField("update_spec", updateSpec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, ItemDefinitions.__updateInput, ItemDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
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
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig);
   }

   public void update(String libraryItemId, ItemModel updateSpec, AsyncCallback<Void> asyncCallback) {
      this.update(libraryItemId, updateSpec, asyncCallback, (InvocationConfig)null);
   }

   public void update(String libraryItemId, ItemModel updateSpec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(ItemDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("library_item_id", libraryItemId);
      strBuilder.addStructField("update_spec", updateSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, ItemDefinitions.__updateInput, ItemDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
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
            return com.vmware.vapi.std.errors.StructDefinitions.notAllowedInCurrentState;
         }
      }), invocationConfig, asyncCallback);
   }
}
