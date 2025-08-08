package com.vmware.cis.tagging;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.SetType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType categoryModel = categoryModelInit();
   public static final StructType tagModel = tagModelInit();

   private static StructType categoryModelInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new IdType("com.vmware.cis.tagging.Category"));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new StringType());
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("cardinality", new EnumType("com.vmware.cis.tagging.category_model.cardinality", CategoryModel.Cardinality.class));
      details = new StructType.FieldNameDetails("cardinality", "cardinality", "getCardinality", "setCardinality");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("associable_types", new SetType(new StringType()));
      details = new StructType.FieldNameDetails("associable_types", "associableTypes", "getAssociableTypes", "setAssociableTypes");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("used_by", new SetType(new StringType()));
      details = new StructType.FieldNameDetails("used_by", "usedBy", "getUsedBy", "setUsedBy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.cis.tagging.category_model", fields, CategoryModel.class, (List)validators, true, Arrays.asList("id"), fieldNameDetails);
   }

   private static StructType tagModelInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new IdType("com.vmware.cis.tagging.Tag"));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("category_id", new IdType("com.vmware.cis.tagging.Category"));
      details = new StructType.FieldNameDetails("category_id", "categoryId", "getCategoryId", "setCategoryId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new StringType());
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("used_by", new SetType(new StringType()));
      details = new StructType.FieldNameDetails("used_by", "usedBy", "getUsedBy", "setUsedBy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.cis.tagging.tag_model", fields, TagModel.class, (List)validators, true, Arrays.asList("id"), fieldNameDetails);
   }
}
