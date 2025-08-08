package com.vmware.vcenter.system_config;

import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PscRegistrationDefinitions {
   public static final StructType info = infoInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new TypeReference<StructType>() {
      public StructType resolve() {
         return PscRegistrationDefinitions.info;
      }
   };
   public static final OperationDef __getDef = __getDefInit();
   public static final StructType __repointInput = __repointInputInit();
   public static final Type __repointOutput = new VoidType();
   public static final OperationDef __repointDef = __repointDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("address", new StringType());
      details = new StructType.FieldNameDetails("address", "address", "getAddress", "setAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("https_port", new IntegerType());
      details = new StructType.FieldNameDetails("https_port", "httpsPort", "getHttpsPort", "setHttpsPort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("sso_domain", new StringType());
      details = new StructType.FieldNameDetails("sso_domain", "ssoDomain", "getSsoDomain", "setSsoDomain");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.system_config.psc_registration.info", fields, PscRegistrationTypes.Info.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/system-config/psc-registration", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __repointInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vcenter.deployment.StructDefinitions.remotePscSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __repointDefInit() {
      OperationDef operationDef = new OperationDef("repoint", "/vcenter/system-config/psc-registration", "POST", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef, __repointDef);
   }
}
