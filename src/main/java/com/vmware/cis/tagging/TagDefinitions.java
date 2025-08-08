package com.vmware.cis.tagging;

import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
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

public class TagDefinitions {
   public static final StructType createSpec = createSpecInit();
   public static final StructType updateSpec = updateSpecInit();
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new IdType("com.vmware.cis.tagging.Tag");
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return StructDefinitions.tagModel;
      }
   };
   public static final StructType __updateInput = __updateInputInit();
   public static final Type __updateOutput = new VoidType();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new IdType("com.vmware.cis.tagging.Tag"));
   public static final StructType __listUsedTagsInput = __listUsedTagsInputInit();
   public static final Type __listUsedTagsOutput = new ListType(new IdType("com.vmware.cis.tagging.Tag"));
   public static final StructType __listTagsForCategoryInput = __listTagsForCategoryInputInit();
   public static final Type __listTagsForCategoryOutput = new ListType(new IdType("com.vmware.cis.tagging.Tag"));
   public static final StructType __addToUsedByInput = __addToUsedByInputInit();
   public static final Type __addToUsedByOutput = new VoidType();
   public static final StructType __removeFromUsedByInput = __removeFromUsedByInputInit();
   public static final Type __removeFromUsedByOutput = new VoidType();
   public static final StructType __revokePropagatingPermissionsInput = __revokePropagatingPermissionsInputInit();
   public static final Type __revokePropagatingPermissionsOutput = new VoidType();

   private static StructType createSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new StringType());
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("category_id", new IdType("com.vmware.cis.tagging.Category"));
      details = new StructType.FieldNameDetails("category_id", "categoryId", "getCategoryId", "setCategoryId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("tag_id", new OptionalType(new IdType("com.vmware.cis.tagging.Tag")));
      details = new StructType.FieldNameDetails("tag_id", "tagId", "getTagId", "setTagId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.cis.tagging.tag.create_spec", fields, TagTypes.CreateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType updateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.cis.tagging.tag.update_spec", fields, TagTypes.UpdateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("create_spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return TagDefinitions.createSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("tag_id", new IdType("com.vmware.cis.tagging.Tag"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __updateInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("tag_id", new IdType("com.vmware.cis.tagging.Tag"));
      fields.put("update_spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return TagDefinitions.updateSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("tag_id", new IdType("com.vmware.cis.tagging.Tag"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __listUsedTagsInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("used_by_entity", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __listTagsForCategoryInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("category_id", new IdType("com.vmware.cis.tagging.Category"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __addToUsedByInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("tag_id", new IdType("com.vmware.cis.tagging.Tag"));
      fields.put("used_by_entity", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __removeFromUsedByInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("tag_id", new IdType("com.vmware.cis.tagging.Tag"));
      fields.put("used_by_entity", new StringType());
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __revokePropagatingPermissionsInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("tag_id", new IdType("com.vmware.cis.tagging.Tag"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}
