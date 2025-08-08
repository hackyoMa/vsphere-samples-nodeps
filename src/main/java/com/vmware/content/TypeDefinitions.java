package com.vmware.content;

import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TypeDefinitions {
   public static final StructType info = infoInit();
   public static final StructType __listInput = __listInputInit();
   public static final com.vmware.vapi.bindings.type.Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return TypeDefinitions.info;
      }
   });

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("description", new StringType());
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new StringType());
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("vendor", new StringType());
      details = new StructType.FieldNameDetails("vendor", "vendor", "getVendor", "setVendor");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("version", new StringType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.content.type.info", fields, TypeTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, com.vmware.vapi.bindings.type.Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}
