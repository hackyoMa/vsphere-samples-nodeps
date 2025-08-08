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

public class TagStub extends Stub implements Tag {
   public TagStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.cis.tagging.tag"), config);
   }

   public TagStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public String create(TagTypes.CreateSpec createSpec) {
      return this.create(createSpec, (InvocationConfig)null);
   }

   public String create(TagTypes.CreateSpec createSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__createInput, this.converter);
      strBuilder.addStructField("create_spec", createSpec);
      String result = null;
      result = (String)this.invokeMethod(new MethodIdentifier(this.ifaceId, "create"), strBuilder, TagDefinitions.__createInput, TagDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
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
      return result;
   }

   public void create(TagTypes.CreateSpec createSpec, AsyncCallback<String> asyncCallback) {
      this.create(createSpec, asyncCallback, (InvocationConfig)null);
   }

   public void create(TagTypes.CreateSpec createSpec, AsyncCallback<String> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__createInput, this.converter);
      strBuilder.addStructField("create_spec", createSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "create"), strBuilder, TagDefinitions.__createInput, TagDefinitions.__createOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public TagModel get(String tagId) {
      return this.get(tagId, (InvocationConfig)null);
   }

   public TagModel get(String tagId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__getInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      TagModel result = null;
      result = (TagModel)this.invokeMethod(new MethodIdentifier(this.ifaceId, "get"), strBuilder, TagDefinitions.__getInput, TagDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void get(String tagId, AsyncCallback<TagModel> asyncCallback) {
      this.get(tagId, asyncCallback, (InvocationConfig)null);
   }

   public void get(String tagId, AsyncCallback<TagModel> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__getInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "get"), strBuilder, TagDefinitions.__getInput, TagDefinitions.__getOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public void update(String tagId, TagTypes.UpdateSpec updateSpec) {
      this.update(tagId, updateSpec, (InvocationConfig)null);
   }

   public void update(String tagId, TagTypes.UpdateSpec updateSpec, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      strBuilder.addStructField("update_spec", updateSpec);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "update"), strBuilder, TagDefinitions.__updateInput, TagDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void update(String tagId, TagTypes.UpdateSpec updateSpec, AsyncCallback<Void> asyncCallback) {
      this.update(tagId, updateSpec, asyncCallback, (InvocationConfig)null);
   }

   public void update(String tagId, TagTypes.UpdateSpec updateSpec, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__updateInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      strBuilder.addStructField("update_spec", updateSpec);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "update"), strBuilder, TagDefinitions.__updateInput, TagDefinitions.__updateOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void delete(String tagId) {
      this.delete(tagId, (InvocationConfig)null);
   }

   public void delete(String tagId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, TagDefinitions.__deleteInput, TagDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void delete(String tagId, AsyncCallback<Void> asyncCallback) {
      this.delete(tagId, asyncCallback, (InvocationConfig)null);
   }

   public void delete(String tagId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__deleteInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "delete"), strBuilder, TagDefinitions.__deleteInput, TagDefinitions.__deleteOutput, Arrays.asList(new TypeReference<StructType>() {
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
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__listInput, this.converter);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list"), strBuilder, TagDefinitions.__listInput, TagDefinitions.__listOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void list(AsyncCallback<List<String>> asyncCallback) {
      this.list(asyncCallback, (InvocationConfig)null);
   }

   public void list(AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__listInput, this.converter);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list"), strBuilder, TagDefinitions.__listInput, TagDefinitions.__listOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public List<String> listUsedTags(String usedByEntity) {
      return this.listUsedTags(usedByEntity, (InvocationConfig)null);
   }

   public List<String> listUsedTags(String usedByEntity, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__listUsedTagsInput, this.converter);
      strBuilder.addStructField("used_by_entity", usedByEntity);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list_used_tags"), strBuilder, TagDefinitions.__listUsedTagsInput, TagDefinitions.__listUsedTagsOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void listUsedTags(String usedByEntity, AsyncCallback<List<String>> asyncCallback) {
      this.listUsedTags(usedByEntity, asyncCallback, (InvocationConfig)null);
   }

   public void listUsedTags(String usedByEntity, AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__listUsedTagsInput, this.converter);
      strBuilder.addStructField("used_by_entity", usedByEntity);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list_used_tags"), strBuilder, TagDefinitions.__listUsedTagsInput, TagDefinitions.__listUsedTagsOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public List<String> listTagsForCategory(String categoryId) {
      return this.listTagsForCategory(categoryId, (InvocationConfig)null);
   }

   public List<String> listTagsForCategory(String categoryId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__listTagsForCategoryInput, this.converter);
      strBuilder.addStructField("category_id", categoryId);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list_tags_for_category"), strBuilder, TagDefinitions.__listTagsForCategoryInput, TagDefinitions.__listTagsForCategoryOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void listTagsForCategory(String categoryId, AsyncCallback<List<String>> asyncCallback) {
      this.listTagsForCategory(categoryId, asyncCallback, (InvocationConfig)null);
   }

   public void listTagsForCategory(String categoryId, AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__listTagsForCategoryInput, this.converter);
      strBuilder.addStructField("category_id", categoryId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list_tags_for_category"), strBuilder, TagDefinitions.__listTagsForCategoryInput, TagDefinitions.__listTagsForCategoryOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public void addToUsedBy(String tagId, String usedByEntity) {
      this.addToUsedBy(tagId, usedByEntity, (InvocationConfig)null);
   }

   public void addToUsedBy(String tagId, String usedByEntity, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__addToUsedByInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      strBuilder.addStructField("used_by_entity", usedByEntity);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "add_to_used_by"), strBuilder, TagDefinitions.__addToUsedByInput, TagDefinitions.__addToUsedByOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void addToUsedBy(String tagId, String usedByEntity, AsyncCallback<Void> asyncCallback) {
      this.addToUsedBy(tagId, usedByEntity, asyncCallback, (InvocationConfig)null);
   }

   public void addToUsedBy(String tagId, String usedByEntity, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__addToUsedByInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      strBuilder.addStructField("used_by_entity", usedByEntity);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "add_to_used_by"), strBuilder, TagDefinitions.__addToUsedByInput, TagDefinitions.__addToUsedByOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public void removeFromUsedBy(String tagId, String usedByEntity) {
      this.removeFromUsedBy(tagId, usedByEntity, (InvocationConfig)null);
   }

   public void removeFromUsedBy(String tagId, String usedByEntity, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__removeFromUsedByInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      strBuilder.addStructField("used_by_entity", usedByEntity);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "remove_from_used_by"), strBuilder, TagDefinitions.__removeFromUsedByInput, TagDefinitions.__removeFromUsedByOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void removeFromUsedBy(String tagId, String usedByEntity, AsyncCallback<Void> asyncCallback) {
      this.removeFromUsedBy(tagId, usedByEntity, asyncCallback, (InvocationConfig)null);
   }

   public void removeFromUsedBy(String tagId, String usedByEntity, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__removeFromUsedByInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      strBuilder.addStructField("used_by_entity", usedByEntity);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "remove_from_used_by"), strBuilder, TagDefinitions.__removeFromUsedByInput, TagDefinitions.__removeFromUsedByOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public void revokePropagatingPermissions(String tagId) {
      this.revokePropagatingPermissions(tagId, (InvocationConfig)null);
   }

   public void revokePropagatingPermissions(String tagId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__revokePropagatingPermissionsInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "revoke_propagating_permissions"), strBuilder, TagDefinitions.__revokePropagatingPermissionsInput, TagDefinitions.__revokePropagatingPermissionsOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void revokePropagatingPermissions(String tagId, AsyncCallback<Void> asyncCallback) {
      this.revokePropagatingPermissions(tagId, asyncCallback, (InvocationConfig)null);
   }

   public void revokePropagatingPermissions(String tagId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagDefinitions.__revokePropagatingPermissionsInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "revoke_propagating_permissions"), strBuilder, TagDefinitions.__revokePropagatingPermissionsInput, TagDefinitions.__revokePropagatingPermissionsOutput, Arrays.asList(new TypeReference<StructType>() {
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
