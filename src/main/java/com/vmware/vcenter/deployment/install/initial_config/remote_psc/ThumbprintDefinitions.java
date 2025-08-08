package com.vmware.vcenter.deployment.install.initial_config.remote_psc;

import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.OptionalType;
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

public class ThumbprintDefinitions {
   public static final StructType remoteSpec = remoteSpecInit();
   public static final StructType __getInput = __getInputInit();
   public static final Type __getOutput = new StringType();
   public static final OperationDef __getDef = __getDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType remoteSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("address", new StringType());
      details = new StructType.FieldNameDetails("address", "address", "getAddress", "setAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("https_port", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("https_port", "httpsPort", "getHttpsPort", "setHttpsPort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.deployment.install.initial_config.remote_psc.thumbprint.remote_spec", fields, ThumbprintTypes.RemoteSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __getInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return ThumbprintDefinitions.remoteSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __getDefInit() {
      OperationDef operationDef = new OperationDef("get", "/vcenter/deployment/install/initial-config/remote-psc/thumbprint", "GET", (String)null, (String)null);
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__getDef);
   }
}
