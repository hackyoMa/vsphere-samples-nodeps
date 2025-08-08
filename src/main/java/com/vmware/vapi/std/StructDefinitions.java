package com.vmware.vapi.std;

import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType authenticationScheme = authenticationSchemeInit();
   public static final StructType dynamicID = dynamicIDInit();
   public static final StructType localizableMessage = localizableMessageInit();

   private static StructType authenticationSchemeInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      return new StructType("com.vmware.vapi.std.authentication_scheme", fields, AuthenticationScheme.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType dynamicIDInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new StringType());
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new IdType((String[])null, "type"));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.std.dynamic_ID", fields, DynamicID.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType localizableMessageInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new StringType());
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("default_message", new StringType());
      details = new StructType.FieldNameDetails("default_message", "defaultMessage", "getDefaultMessage", "setDefaultMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("args", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("args", "args", "getArgs", "setArgs");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.std.localizable_message", fields, LocalizableMessage.class, (List)validators, false, (List)null, fieldNameDetails);
   }
}
