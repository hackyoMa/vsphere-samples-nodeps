package com.vmware.appliance.system;

import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class VersionDefinitions {
   public static final StructType versionStruct = versionStructInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return VersionDefinitions.versionStruct;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType versionStructInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("version", new StringType());
      details = new StructType.FieldNameDetails("version", "version", "getVersion", "setVersion");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("product", new StringType());
      details = new StructType.FieldNameDetails("product", "product", "getProduct", "setProduct");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("build", new StringType());
      details = new StructType.FieldNameDetails("build", "build", "getBuild", "setBuild");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new StringType());
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("summary", new StringType());
      details = new StructType.FieldNameDetails("summary", "summary", "getSummary", "setSummary");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("releasedate", new StringType());
      details = new StructType.FieldNameDetails("releasedate", "releasedate", "getReleasedate", "setReleasedate");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("install_time", new StringType());
      details = new StructType.FieldNameDetails("install_time", "installTime", "getInstallTime", "setInstallTime");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.system.version.version_struct", fields, VersionTypes.VersionStruct.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/appliance/system/version", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef);
   }
}
