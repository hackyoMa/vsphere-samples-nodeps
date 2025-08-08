package com.vmware.vapi.metadata.privilege;

import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType componentData = componentDataInit();
   public static final StructType componentInfo = componentInfoInit();
   public static final StructType operationInfo = operationInfoInit();
   public static final StructType packageInfo = packageInfoInit();
   public static final StructType privilegeInfo = privilegeInfoInit();
   public static final StructType serviceInfo = serviceInfoInit();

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
      return new StructType("com.vmware.vapi.metadata.privilege.component_data", fields, ComponentData.class, (List)validators, false, (List)null, fieldNameDetails);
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
      return new StructType("com.vmware.vapi.metadata.privilege.component_info", fields, ComponentInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType operationInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("privileges", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("privileges", "privileges", "getPrivileges", "setPrivileges");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("privilege_info", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.privilegeInfo;
         }
      }));
      details = new StructType.FieldNameDetails("privilege_info", "privilegeInfo", "getPrivilegeInfo", "setPrivilegeInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.privilege.operation_info", fields, OperationInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType packageInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("privileges", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("privileges", "privileges", "getPrivileges", "setPrivileges");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("services", new MapType(new IdType("com.vmware.vapi.service"), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.serviceInfo;
         }
      }));
      details = new StructType.FieldNameDetails("services", "services", "getServices", "setServices");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.privilege.package_info", fields, PackageInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType privilegeInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("property_path", new StringType());
      details = new StructType.FieldNameDetails("property_path", "propertyPath", "getPropertyPath", "setPropertyPath");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("privileges", new ListType(new StringType()));
      details = new StructType.FieldNameDetails("privileges", "privileges", "getPrivileges", "setPrivileges");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.privilege.privilege_info", fields, PrivilegeInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType serviceInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("operations", new MapType(new IdType("com.vmware.vapi.operation"), new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.operationInfo;
         }
      }));
      details = new StructType.FieldNameDetails("operations", "operations", "getOperations", "setOperations");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.metadata.privilege.service_info", fields, ServiceInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }
}
