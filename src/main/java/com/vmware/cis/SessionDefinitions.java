package com.vmware.cis;

import com.vmware.vapi.bindings.type.DateTimeType;
import com.vmware.vapi.bindings.type.SecretType;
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

public class SessionDefinitions {
   public static final StructType info = infoInit();
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new SecretType();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return SessionDefinitions.info;
      }
   };

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("user", new StringType());
      details = new StructType.FieldNameDetails("user", "user", "getUser", "setUser");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("created_time", new DateTimeType());
      details = new StructType.FieldNameDetails("created_time", "createdTime", "getCreatedTime", "setCreatedTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("last_accessed_time", new DateTimeType());
      details = new StructType.FieldNameDetails("last_accessed_time", "lastAccessedTime", "getLastAccessedTime", "setLastAccessedTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.cis.session.info", fields, SessionTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}
