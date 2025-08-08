package com.vmware.vapi.metadata.authentication;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType authenticationInfo = authenticationInfoInit();
   public static final StructType componentData = componentDataInit();
   public static final StructType componentInfo = componentInfoInit();
   public static final StructType operationInfo = operationInfoInit();
   public static final StructType packageInfo = packageInfoInit();
   public static final StructType serviceInfo = serviceInfoInit();

   private static StructType authenticationInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("scheme_type", new EnumType("com.vmware.vapi.metadata.authentication.authentication_info.scheme_type", AuthenticationInfo.SchemeType.class));
      details = new StructType.FieldNameDetails("scheme_type", "schemeType", "getSchemeType", "setSchemeType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("session_manager", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("session_manager", "sessionManager", "getSessionManager", "setSessionManager");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("scheme", new StringType());
      details = new StructType.FieldNameDetails("scheme", "scheme", "getScheme", "setScheme");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("SESSION_AWARE", Arrays.asList(new UnionValidator.FieldData("session_manager", false)));
      caseFields.put("SESSIONLESS", Arrays.asList());
      validators.add(new UnionValidator("scheme_type", caseFields));
      return new StructType("com.vmware.vapi.metadata.authentication.authentication_info", fields, AuthenticationInfo.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType componentDataInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("info", new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.componentInfo;
         }
      });
      details = new StructType.FieldNameDetails("info", "info", "getInfo", "setInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("fingerprint", new StringType());
      details = new StructType.FieldNameDetails("fingerprint", "fingerprint", "getFingerprint", "setFingerprint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.authentication.component_data", fields, ComponentData.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType componentInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("packages", new MapType(new IdType("com.vmware.vapi.package"), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.packageInfo;
         }
      }));
      details = new StructType.FieldNameDetails("packages", "packages", "getPackages", "setPackages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.authentication.component_info", fields, ComponentInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType operationInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("schemes", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.authenticationInfo;
         }
      }));
      details = new StructType.FieldNameDetails("schemes", "schemes", "getSchemes", "setSchemes");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.authentication.operation_info", fields, OperationInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType packageInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("schemes", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.authenticationInfo;
         }
      }));
      details = new StructType.FieldNameDetails("schemes", "schemes", "getSchemes", "setSchemes");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("services", new MapType(new IdType("com.vmware.vapi.service"), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.serviceInfo;
         }
      }));
      details = new StructType.FieldNameDetails("services", "services", "getServices", "setServices");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.authentication.package_info", fields, PackageInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType serviceInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("schemes", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.authenticationInfo;
         }
      }));
      details = new StructType.FieldNameDetails("schemes", "schemes", "getSchemes", "setSchemes");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("operations", new MapType(new IdType("com.vmware.vapi.operation"), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.operationInfo;
         }
      }));
      details = new StructType.FieldNameDetails("operations", "operations", "getOperations", "setOperations");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.authentication.service_info", fields, ServiceInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }
}
