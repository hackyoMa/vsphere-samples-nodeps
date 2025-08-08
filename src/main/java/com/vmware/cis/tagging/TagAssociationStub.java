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
import com.vmware.vapi.std.DynamicID;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class TagAssociationStub extends Stub implements TagAssociation {
   public TagAssociationStub(ApiProvider apiProvider, TypeConverter typeConverter, StubConfigurationBase config) {
      super(apiProvider, typeConverter, new InterfaceIdentifier("com.vmware.cis.tagging.tag_association"), config);
   }

   public TagAssociationStub(ApiProvider apiProvider, StubConfigurationBase config) {
      this(apiProvider, (TypeConverter)null, config);
   }

   public void attach(String tagId, DynamicID objectId) {
      this.attach(tagId, objectId, (InvocationConfig)null);
   }

   public void attach(String tagId, DynamicID objectId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__attachInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      strBuilder.addStructField("object_id", objectId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "attach"), strBuilder, TagAssociationDefinitions.__attachInput, TagAssociationDefinitions.__attachOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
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
   }

   public void attach(String tagId, DynamicID objectId, AsyncCallback<Void> asyncCallback) {
      this.attach(tagId, objectId, asyncCallback, (InvocationConfig)null);
   }

   public void attach(String tagId, DynamicID objectId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__attachInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      strBuilder.addStructField("object_id", objectId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "attach"), strBuilder, TagAssociationDefinitions.__attachInput, TagAssociationDefinitions.__attachOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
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

   public TagAssociationTypes.BatchResult attachMultipleTagsToObject(DynamicID objectId, List<String> tagIds) {
      return this.attachMultipleTagsToObject(objectId, tagIds, (InvocationConfig)null);
   }

   public TagAssociationTypes.BatchResult attachMultipleTagsToObject(DynamicID objectId, List<String> tagIds, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__attachMultipleTagsToObjectInput, this.converter);
      strBuilder.addStructField("object_id", objectId);
      strBuilder.addStructField("tag_ids", tagIds);
      TagAssociationTypes.BatchResult result = null;
      result = (TagAssociationTypes.BatchResult)this.invokeMethod(new MethodIdentifier(this.ifaceId, "attach_multiple_tags_to_object"), strBuilder, TagAssociationDefinitions.__attachMultipleTagsToObjectInput, TagAssociationDefinitions.__attachMultipleTagsToObjectOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void attachMultipleTagsToObject(DynamicID objectId, List<String> tagIds, AsyncCallback<TagAssociationTypes.BatchResult> asyncCallback) {
      this.attachMultipleTagsToObject(objectId, tagIds, asyncCallback, (InvocationConfig)null);
   }

   public void attachMultipleTagsToObject(DynamicID objectId, List<String> tagIds, AsyncCallback<TagAssociationTypes.BatchResult> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__attachMultipleTagsToObjectInput, this.converter);
      strBuilder.addStructField("object_id", objectId);
      strBuilder.addStructField("tag_ids", tagIds);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "attach_multiple_tags_to_object"), strBuilder, TagAssociationDefinitions.__attachMultipleTagsToObjectInput, TagAssociationDefinitions.__attachMultipleTagsToObjectOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public TagAssociationTypes.BatchResult attachTagToMultipleObjects(String tagId, List<DynamicID> objectIds) {
      return this.attachTagToMultipleObjects(tagId, objectIds, (InvocationConfig)null);
   }

   public TagAssociationTypes.BatchResult attachTagToMultipleObjects(String tagId, List<DynamicID> objectIds, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__attachTagToMultipleObjectsInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      strBuilder.addStructField("object_ids", objectIds);
      TagAssociationTypes.BatchResult result = null;
      result = (TagAssociationTypes.BatchResult)this.invokeMethod(new MethodIdentifier(this.ifaceId, "attach_tag_to_multiple_objects"), strBuilder, TagAssociationDefinitions.__attachTagToMultipleObjectsInput, TagAssociationDefinitions.__attachTagToMultipleObjectsOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void attachTagToMultipleObjects(String tagId, List<DynamicID> objectIds, AsyncCallback<TagAssociationTypes.BatchResult> asyncCallback) {
      this.attachTagToMultipleObjects(tagId, objectIds, asyncCallback, (InvocationConfig)null);
   }

   public void attachTagToMultipleObjects(String tagId, List<DynamicID> objectIds, AsyncCallback<TagAssociationTypes.BatchResult> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__attachTagToMultipleObjectsInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      strBuilder.addStructField("object_ids", objectIds);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "attach_tag_to_multiple_objects"), strBuilder, TagAssociationDefinitions.__attachTagToMultipleObjectsInput, TagAssociationDefinitions.__attachTagToMultipleObjectsOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public void detach(String tagId, DynamicID objectId) {
      this.detach(tagId, objectId, (InvocationConfig)null);
   }

   public void detach(String tagId, DynamicID objectId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__detachInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      strBuilder.addStructField("object_id", objectId);
      this.invokeMethod(new MethodIdentifier(this.ifaceId, "detach"), strBuilder, TagAssociationDefinitions.__detachInput, TagAssociationDefinitions.__detachOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
   }

   public void detach(String tagId, DynamicID objectId, AsyncCallback<Void> asyncCallback) {
      this.detach(tagId, objectId, asyncCallback, (InvocationConfig)null);
   }

   public void detach(String tagId, DynamicID objectId, AsyncCallback<Void> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__detachInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      strBuilder.addStructField("object_id", objectId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "detach"), strBuilder, TagAssociationDefinitions.__detachInput, TagAssociationDefinitions.__detachOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public TagAssociationTypes.BatchResult detachMultipleTagsFromObject(DynamicID objectId, List<String> tagIds) {
      return this.detachMultipleTagsFromObject(objectId, tagIds, (InvocationConfig)null);
   }

   public TagAssociationTypes.BatchResult detachMultipleTagsFromObject(DynamicID objectId, List<String> tagIds, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__detachMultipleTagsFromObjectInput, this.converter);
      strBuilder.addStructField("object_id", objectId);
      strBuilder.addStructField("tag_ids", tagIds);
      TagAssociationTypes.BatchResult result = null;
      result = (TagAssociationTypes.BatchResult)this.invokeMethod(new MethodIdentifier(this.ifaceId, "detach_multiple_tags_from_object"), strBuilder, TagAssociationDefinitions.__detachMultipleTagsFromObjectInput, TagAssociationDefinitions.__detachMultipleTagsFromObjectOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void detachMultipleTagsFromObject(DynamicID objectId, List<String> tagIds, AsyncCallback<TagAssociationTypes.BatchResult> asyncCallback) {
      this.detachMultipleTagsFromObject(objectId, tagIds, asyncCallback, (InvocationConfig)null);
   }

   public void detachMultipleTagsFromObject(DynamicID objectId, List<String> tagIds, AsyncCallback<TagAssociationTypes.BatchResult> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__detachMultipleTagsFromObjectInput, this.converter);
      strBuilder.addStructField("object_id", objectId);
      strBuilder.addStructField("tag_ids", tagIds);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "detach_multiple_tags_from_object"), strBuilder, TagAssociationDefinitions.__detachMultipleTagsFromObjectInput, TagAssociationDefinitions.__detachMultipleTagsFromObjectOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public TagAssociationTypes.BatchResult detachTagFromMultipleObjects(String tagId, List<DynamicID> objectIds) {
      return this.detachTagFromMultipleObjects(tagId, objectIds, (InvocationConfig)null);
   }

   public TagAssociationTypes.BatchResult detachTagFromMultipleObjects(String tagId, List<DynamicID> objectIds, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__detachTagFromMultipleObjectsInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      strBuilder.addStructField("object_ids", objectIds);
      TagAssociationTypes.BatchResult result = null;
      result = (TagAssociationTypes.BatchResult)this.invokeMethod(new MethodIdentifier(this.ifaceId, "detach_tag_from_multiple_objects"), strBuilder, TagAssociationDefinitions.__detachTagFromMultipleObjectsInput, TagAssociationDefinitions.__detachTagFromMultipleObjectsOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void detachTagFromMultipleObjects(String tagId, List<DynamicID> objectIds, AsyncCallback<TagAssociationTypes.BatchResult> asyncCallback) {
      this.detachTagFromMultipleObjects(tagId, objectIds, asyncCallback, (InvocationConfig)null);
   }

   public void detachTagFromMultipleObjects(String tagId, List<DynamicID> objectIds, AsyncCallback<TagAssociationTypes.BatchResult> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__detachTagFromMultipleObjectsInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      strBuilder.addStructField("object_ids", objectIds);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "detach_tag_from_multiple_objects"), strBuilder, TagAssociationDefinitions.__detachTagFromMultipleObjectsInput, TagAssociationDefinitions.__detachTagFromMultipleObjectsOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<DynamicID> listAttachedObjects(String tagId) {
      return this.listAttachedObjects(tagId, (InvocationConfig)null);
   }

   public List<DynamicID> listAttachedObjects(String tagId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__listAttachedObjectsInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      List<DynamicID> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list_attached_objects"), strBuilder, TagAssociationDefinitions.__listAttachedObjectsInput, TagAssociationDefinitions.__listAttachedObjectsOutput, Arrays.asList(new TypeReference<StructType>() {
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

   public void listAttachedObjects(String tagId, AsyncCallback<List<DynamicID>> asyncCallback) {
      this.listAttachedObjects(tagId, asyncCallback, (InvocationConfig)null);
   }

   public void listAttachedObjects(String tagId, AsyncCallback<List<DynamicID>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__listAttachedObjectsInput, this.converter);
      strBuilder.addStructField("tag_id", tagId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list_attached_objects"), strBuilder, TagAssociationDefinitions.__listAttachedObjectsInput, TagAssociationDefinitions.__listAttachedObjectsOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.notFound;
         }
      }, new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<TagAssociationTypes.TagToObjects> listAttachedObjectsOnTags(List<String> tagIds) {
      return this.listAttachedObjectsOnTags(tagIds, (InvocationConfig)null);
   }

   public List<TagAssociationTypes.TagToObjects> listAttachedObjectsOnTags(List<String> tagIds, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__listAttachedObjectsOnTagsInput, this.converter);
      strBuilder.addStructField("tag_ids", tagIds);
      List<TagAssociationTypes.TagToObjects> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list_attached_objects_on_tags"), strBuilder, TagAssociationDefinitions.__listAttachedObjectsOnTagsInput, TagAssociationDefinitions.__listAttachedObjectsOnTagsOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void listAttachedObjectsOnTags(List<String> tagIds, AsyncCallback<List<TagAssociationTypes.TagToObjects>> asyncCallback) {
      this.listAttachedObjectsOnTags(tagIds, asyncCallback, (InvocationConfig)null);
   }

   public void listAttachedObjectsOnTags(List<String> tagIds, AsyncCallback<List<TagAssociationTypes.TagToObjects>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__listAttachedObjectsOnTagsInput, this.converter);
      strBuilder.addStructField("tag_ids", tagIds);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list_attached_objects_on_tags"), strBuilder, TagAssociationDefinitions.__listAttachedObjectsOnTagsInput, TagAssociationDefinitions.__listAttachedObjectsOnTagsOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public List<String> listAttachedTags(DynamicID objectId) {
      return this.listAttachedTags(objectId, (InvocationConfig)null);
   }

   public List<String> listAttachedTags(DynamicID objectId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__listAttachedTagsInput, this.converter);
      strBuilder.addStructField("object_id", objectId);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list_attached_tags"), strBuilder, TagAssociationDefinitions.__listAttachedTagsInput, TagAssociationDefinitions.__listAttachedTagsOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void listAttachedTags(DynamicID objectId, AsyncCallback<List<String>> asyncCallback) {
      this.listAttachedTags(objectId, asyncCallback, (InvocationConfig)null);
   }

   public void listAttachedTags(DynamicID objectId, AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__listAttachedTagsInput, this.converter);
      strBuilder.addStructField("object_id", objectId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list_attached_tags"), strBuilder, TagAssociationDefinitions.__listAttachedTagsInput, TagAssociationDefinitions.__listAttachedTagsOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }

   public List<TagAssociationTypes.ObjectToTags> listAttachedTagsOnObjects(List<DynamicID> objectIds) {
      return this.listAttachedTagsOnObjects(objectIds, (InvocationConfig)null);
   }

   public List<TagAssociationTypes.ObjectToTags> listAttachedTagsOnObjects(List<DynamicID> objectIds, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__listAttachedTagsOnObjectsInput, this.converter);
      strBuilder.addStructField("object_ids", objectIds);
      List<TagAssociationTypes.ObjectToTags> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list_attached_tags_on_objects"), strBuilder, TagAssociationDefinitions.__listAttachedTagsOnObjectsInput, TagAssociationDefinitions.__listAttachedTagsOnObjectsOutput, (Collection)null, invocationConfig);
      return result;
   }

   public void listAttachedTagsOnObjects(List<DynamicID> objectIds, AsyncCallback<List<TagAssociationTypes.ObjectToTags>> asyncCallback) {
      this.listAttachedTagsOnObjects(objectIds, asyncCallback, (InvocationConfig)null);
   }

   public void listAttachedTagsOnObjects(List<DynamicID> objectIds, AsyncCallback<List<TagAssociationTypes.ObjectToTags>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__listAttachedTagsOnObjectsInput, this.converter);
      strBuilder.addStructField("object_ids", objectIds);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list_attached_tags_on_objects"), strBuilder, TagAssociationDefinitions.__listAttachedTagsOnObjectsInput, TagAssociationDefinitions.__listAttachedTagsOnObjectsOutput, (Collection)null, invocationConfig, asyncCallback);
   }

   public List<String> listAttachableTags(DynamicID objectId) {
      return this.listAttachableTags(objectId, (InvocationConfig)null);
   }

   public List<String> listAttachableTags(DynamicID objectId, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__listAttachableTagsInput, this.converter);
      strBuilder.addStructField("object_id", objectId);
      List<String> result = null;
      result = (List)this.invokeMethod(new MethodIdentifier(this.ifaceId, "list_attachable_tags"), strBuilder, TagAssociationDefinitions.__listAttachableTagsInput, TagAssociationDefinitions.__listAttachableTagsOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig);
      return result;
   }

   public void listAttachableTags(DynamicID objectId, AsyncCallback<List<String>> asyncCallback) {
      this.listAttachableTags(objectId, asyncCallback, (InvocationConfig)null);
   }

   public void listAttachableTags(DynamicID objectId, AsyncCallback<List<String>> asyncCallback, InvocationConfig invocationConfig) {
      StructValueBuilder strBuilder = new StructValueBuilder(TagAssociationDefinitions.__listAttachableTagsInput, this.converter);
      strBuilder.addStructField("object_id", objectId);
      this.invokeMethodAsync(new MethodIdentifier(this.ifaceId, "list_attachable_tags"), strBuilder, TagAssociationDefinitions.__listAttachableTagsInput, TagAssociationDefinitions.__listAttachableTagsOutput, Arrays.asList(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.unauthorized;
         }
      }), invocationConfig, asyncCallback);
   }
}
