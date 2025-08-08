package com.vmware.cis.tagging;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TagAssociationDefinitions {
   public static final StructType batchResult = batchResultInit();
   public static final StructType tagToObjects = tagToObjectsInit();
   public static final StructType objectToTags = objectToTagsInit();
   public static final StructType __attachInput = __attachInputInit();
   public static final Type __attachOutput = new VoidType();
   public static final StructType __attachMultipleTagsToObjectInput = __attachMultipleTagsToObjectInputInit();
   public static final Type __attachMultipleTagsToObjectOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return TagAssociationDefinitions.batchResult;
      }
   };
   public static final StructType __attachTagToMultipleObjectsInput = __attachTagToMultipleObjectsInputInit();
   public static final Type __attachTagToMultipleObjectsOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return TagAssociationDefinitions.batchResult;
      }
   };
   public static final StructType __detachInput = __detachInputInit();
   public static final Type __detachOutput = new VoidType();
   public static final StructType __detachMultipleTagsFromObjectInput = __detachMultipleTagsFromObjectInputInit();
   public static final Type __detachMultipleTagsFromObjectOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return TagAssociationDefinitions.batchResult;
      }
   };
   public static final StructType __detachTagFromMultipleObjectsInput = __detachTagFromMultipleObjectsInputInit();
   public static final Type __detachTagFromMultipleObjectsOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return TagAssociationDefinitions.batchResult;
      }
   };
   public static final StructType __listAttachedObjectsInput = __listAttachedObjectsInputInit();
   public static final Type __listAttachedObjectsOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return com.vmware.vapi.std.StructDefinitions.dynamicID;
      }
   });
   public static final StructType __listAttachedObjectsOnTagsInput = __listAttachedObjectsOnTagsInputInit();
   public static final Type __listAttachedObjectsOnTagsOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return TagAssociationDefinitions.tagToObjects;
      }
   });
   public static final StructType __listAttachedTagsInput = __listAttachedTagsInputInit();
   public static final Type __listAttachedTagsOutput = new ListType(new IdType("com.vmware.cis.tagging.Tag"));
   public static final StructType __listAttachedTagsOnObjectsInput = __listAttachedTagsOnObjectsInputInit();
   public static final Type __listAttachedTagsOnObjectsOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return TagAssociationDefinitions.objectToTags;
      }
   });
   public static final StructType __listAttachableTagsInput = __listAttachableTagsInputInit();
   public static final Type __listAttachableTagsOutput = new ListType(new IdType("com.vmware.cis.tagging.Tag"));

   private static StructType batchResultInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("success", new BooleanType());
      details = new StructType.FieldNameDetails("success", "success", "getSuccess", "setSuccess");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error_messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("error_messages", "errorMessages", "getErrorMessages", "setErrorMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.cis.tagging.tag_association.batch_result", fields, TagAssociationTypes.BatchResult.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType tagToObjectsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("tag_id", new IdType("com.vmware.cis.tagging.Tag"));
      details = new StructType.FieldNameDetails("tag_id", "tagId", "getTagId", "setTagId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("object_ids", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.dynamicID;
         }
      }));
      details = new StructType.FieldNameDetails("object_ids", "objectIds", "getObjectIds", "setObjectIds");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.cis.tagging.tag_association.tag_to_objects", fields, TagAssociationTypes.TagToObjects.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType objectToTagsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("object_id", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.dynamicID;
         }
      });
      details = new StructType.FieldNameDetails("object_id", "objectId", "getObjectId", "setObjectId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("tag_ids", new ListType(new IdType("com.vmware.cis.tagging.Tag")));
      details = new StructType.FieldNameDetails("tag_ids", "tagIds", "getTagIds", "setTagIds");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.cis.tagging.tag_association.object_to_tags", fields, TagAssociationTypes.ObjectToTags.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __attachInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("tag_id", new IdType("com.vmware.cis.tagging.Tag"));
      fields.put("object_id", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.dynamicID;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __attachMultipleTagsToObjectInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("object_id", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.dynamicID;
         }
      });
      fields.put("tag_ids", new ListType(new IdType("com.vmware.cis.tagging.Tag")));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __attachTagToMultipleObjectsInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("tag_id", new IdType("com.vmware.cis.tagging.Tag"));
      fields.put("object_ids", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.dynamicID;
         }
      }));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __detachInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("tag_id", new IdType("com.vmware.cis.tagging.Tag"));
      fields.put("object_id", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.dynamicID;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __detachMultipleTagsFromObjectInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("object_id", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.dynamicID;
         }
      });
      fields.put("tag_ids", new ListType(new IdType("com.vmware.cis.tagging.Tag")));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __detachTagFromMultipleObjectsInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("tag_id", new IdType("com.vmware.cis.tagging.Tag"));
      fields.put("object_ids", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.dynamicID;
         }
      }));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __listAttachedObjectsInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("tag_id", new IdType("com.vmware.cis.tagging.Tag"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __listAttachedObjectsOnTagsInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("tag_ids", new ListType(new IdType("com.vmware.cis.tagging.Tag")));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __listAttachedTagsInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("object_id", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.dynamicID;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __listAttachedTagsOnObjectsInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("object_ids", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.dynamicID;
         }
      }));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __listAttachableTagsInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("object_id", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.dynamicID;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}
