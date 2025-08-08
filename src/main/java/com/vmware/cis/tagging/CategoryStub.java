package com.vmware.cis.tagging;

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

public class CategoryStub extends Stub implements Category {
   public CategoryStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.cis.tagging.category"), config);
   }

   public CategoryStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public String create(CategoryTypes.CreateSpec createSpec) {
      return this.create(createSpec, (InvocationConfig)null);
   }

   public String create(CategoryTypes.CreateSpec createSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__createInput, this.converter);
      strBuilder.addStructField("create_spec", createSpec);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, CategoryDefinitions.__createInput, CategoryDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyExists;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void create(CategoryTypes.CreateSpec createSpec, AsyncCallback<String> asyncCallback) {
      this.create(createSpec, asyncCallback, (InvocationConfig)null);
   }

   public void create(CategoryTypes.CreateSpec createSpec, AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__createInput, this.converter);
      strBuilder.addStructField("create_spec", createSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, CategoryDefinitions.__createInput, CategoryDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyExists;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public CategoryModel get(String categoryId) {
      return this.get(categoryId, (InvocationConfig)null);
   }

   public CategoryModel get(String categoryId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__getInput, this.converter);
      strBuilder.addStructField("category_id", categoryId);
      CategoryModel result = null;
      result = (CategoryModel)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, CategoryDefinitions.__getInput, CategoryDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void get(String categoryId, AsyncCallback<CategoryModel> asyncCallback) {
      this.get(categoryId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String categoryId, AsyncCallback<CategoryModel> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__getInput, this.converter);
      strBuilder.addStructField("category_id", categoryId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, CategoryDefinitions.__getInput, CategoryDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public void update(String categoryId, CategoryTypes.UpdateSpec updateSpec) {
      this.update(categoryId, updateSpec, (InvocationConfig)null);
   }

   public void update(String categoryId, CategoryTypes.UpdateSpec updateSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("category_id", categoryId);
      strBuilder.addStructField("update_spec", updateSpec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, CategoryDefinitions.__updateInput, CategoryDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyExists;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void update(String categoryId, CategoryTypes.UpdateSpec updateSpec, AsyncCallback<Void> asyncCallback) {
      this.update(categoryId, updateSpec, asyncCallback, (InvocationConfig)null);
   }

   public void update(String categoryId, CategoryTypes.UpdateSpec updateSpec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("category_id", categoryId);
      strBuilder.addStructField("update_spec", updateSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, CategoryDefinitions.__updateInput, CategoryDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.alreadyExists;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.invalidArgument;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public void delete(String categoryId) {
      this.delete(categoryId, (InvocationConfig)null);
   }

   public void delete(String categoryId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("category_id", categoryId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, CategoryDefinitions.__deleteInput, CategoryDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void delete(String categoryId, AsyncCallback<Void> asyncCallback) {
      this.delete(categoryId, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String categoryId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("category_id", categoryId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, CategoryDefinitions.__deleteInput, CategoryDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<String> list() {
      return this.list((InvocationConfig)null);
   }

   public List<String> list(InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__listInput, this.converter);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, CategoryDefinitions.__listInput, CategoryDefinitions.__listOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<String>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, CategoryDefinitions.__listInput, CategoryDefinitions.__listOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public List<String> listUsedCategories(String usedByEntity) {
      return this.listUsedCategories(usedByEntity, (InvocationConfig)null);
   }

   public List<String> listUsedCategories(String usedByEntity, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__listUsedCategoriesInput, this.converter);
      strBuilder.addStructField("used_by_entity", usedByEntity);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list_used_categories"), strBuilder, CategoryDefinitions.__listUsedCategoriesInput, CategoryDefinitions.__listUsedCategoriesOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void listUsedCategories(String usedByEntity, AsyncCallback<List<String>> asyncCallback) {
      this.listUsedCategories(usedByEntity, asyncCallback, (InvocationConfig)null);
   }

   public void listUsedCategories(String usedByEntity, AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__listUsedCategoriesInput, this.converter);
      strBuilder.addStructField("used_by_entity", usedByEntity);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list_used_categories"), strBuilder, CategoryDefinitions.__listUsedCategoriesInput, CategoryDefinitions.__listUsedCategoriesOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public void addToUsedBy(String categoryId, String usedByEntity) {
      this.addToUsedBy(categoryId, usedByEntity, (InvocationConfig)null);
   }

   public void addToUsedBy(String categoryId, String usedByEntity, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__addToUsedByInput, this.converter);
      strBuilder.addStructField("category_id", categoryId);
      strBuilder.addStructField("used_by_entity", usedByEntity);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "add_to_used_by"), strBuilder, CategoryDefinitions.__addToUsedByInput, CategoryDefinitions.__addToUsedByOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void addToUsedBy(String categoryId, String usedByEntity, AsyncCallback<Void> asyncCallback) {
      this.addToUsedBy(categoryId, usedByEntity, asyncCallback, (InvocationConfig)null);
   }

   public void addToUsedBy(String categoryId, String usedByEntity, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__addToUsedByInput, this.converter);
      strBuilder.addStructField("category_id", categoryId);
      strBuilder.addStructField("used_by_entity", usedByEntity);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "add_to_used_by"), strBuilder, CategoryDefinitions.__addToUsedByInput, CategoryDefinitions.__addToUsedByOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public void removeFromUsedBy(String categoryId, String usedByEntity) {
      this.removeFromUsedBy(categoryId, usedByEntity, (InvocationConfig)null);
   }

   public void removeFromUsedBy(String categoryId, String usedByEntity, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__removeFromUsedByInput, this.converter);
      strBuilder.addStructField("category_id", categoryId);
      strBuilder.addStructField("used_by_entity", usedByEntity);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "remove_from_used_by"), strBuilder, CategoryDefinitions.__removeFromUsedByInput, CategoryDefinitions.__removeFromUsedByOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void removeFromUsedBy(String categoryId, String usedByEntity, AsyncCallback<Void> asyncCallback) {
      this.removeFromUsedBy(categoryId, usedByEntity, asyncCallback, (InvocationConfig)null);
   }

   public void removeFromUsedBy(String categoryId, String usedByEntity, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__removeFromUsedByInput, this.converter);
      strBuilder.addStructField("category_id", categoryId);
      strBuilder.addStructField("used_by_entity", usedByEntity);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "remove_from_used_by"), strBuilder, CategoryDefinitions.__removeFromUsedByInput, CategoryDefinitions.__removeFromUsedByOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public void revokePropagatingPermissions(String categoryId) {
      this.revokePropagatingPermissions(categoryId, (InvocationConfig)null);
   }

   public void revokePropagatingPermissions(String categoryId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__revokePropagatingPermissionsInput, this.converter);
      strBuilder.addStructField("category_id", categoryId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "revoke_propagating_permissions"), strBuilder, CategoryDefinitions.__revokePropagatingPermissionsInput, CategoryDefinitions.__revokePropagatingPermissionsOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void revokePropagatingPermissions(String categoryId, AsyncCallback<Void> asyncCallback) {
      this.revokePropagatingPermissions(categoryId, asyncCallback, (InvocationConfig)null);
   }

   public void revokePropagatingPermissions(String categoryId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(CategoryDefinitions.__revokePropagatingPermissionsInput, this.converter);
      strBuilder.addStructField("category_id", categoryId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "revoke_propagating_permissions"), strBuilder, CategoryDefinitions.__revokePropagatingPermissionsInput, CategoryDefinitions.__revokePropagatingPermissionsOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }
}
