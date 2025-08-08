package com.vmware.vcenter;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SecretType;
import com.vmware.vapi.bindings.type.SetType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.bindings.type.VoidType;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.OperationDef;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class HostDefinitions {
   public static final StructType createSpec = createSpecInit();
   public static final StructType filterSpec = filterSpecInit();
   public static final StructType summary = summaryInit();
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new IdType("HostSystem");
   public static final OperationDef __createDef = __createDefInit();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();
   public static final OperationDef __deleteDef = __deleteDefInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return HostDefinitions.summary;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final StructType __connectInput = __connectInputInit();
   public static final Type __connectOutput = new VoidType();
   public static final OperationDef __connectDef = __connectDefInit();
   public static final StructType __disconnectInput = __disconnectInputInit();
   public static final Type __disconnectOutput = new VoidType();
   public static final OperationDef __disconnectDef = __disconnectDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType createSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("hostname", new StringType());
      details = new StructType.FieldNameDetails("hostname", "hostname", "getHostname", "setHostname");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("port", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("port", "port", "getPort", "setPort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user_name", new StringType());
      details = new StructType.FieldNameDetails("user_name", "userName", "getUserName", "setUserName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("password", new SecretType());
      details = new StructType.FieldNameDetails("password", "password", "getPassword", "setPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("folder", new OptionalType(new IdType("Folder")));
      details = new StructType.FieldNameDetails("folder", "folder", "getFolder", "setFolder");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("thumbprint_verification", new EnumType("com.vmware.vcenter.host.create_spec.thumbprint_verification", HostTypes.CreateSpec.ThumbprintVerification.class));
      details = new StructType.FieldNameDetails("thumbprint_verification", "thumbprintVerification", "getThumbprintVerification", "setThumbprintVerification");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("thumbprint", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("thumbprint", "thumbprint", "getThumbprint", "setThumbprint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("force_add", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("force_add", "forceAdd", "getForceAdd", "setForceAdd");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("THUMBPRINT", Arrays.asList(new UnionValidator.FieldData("thumbprint", false)));
      caseFields.put("NONE", Arrays.asList());
      validators.add(new UnionValidator("thumbprint_verification", caseFields));
      return new StructType("com.vmware.vcenter.host.create_spec", fields, HostTypes.CreateSpec.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType filterSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("hosts", new OptionalType(new SetType(new IdType("HostSystem"))));
      details = new StructType.FieldNameDetails("hosts", "hosts", "getHosts", "setHosts");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("names", new OptionalType(new SetType(new StringType())));
      details = new StructType.FieldNameDetails("names", "names", "getNames", "setNames");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("folders", new OptionalType(new SetType(new IdType("Folder"))));
      details = new StructType.FieldNameDetails("folders", "folders", "getFolders", "setFolders");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("datacenters", new OptionalType(new SetType(new IdType("Datacenter"))));
      details = new StructType.FieldNameDetails("datacenters", "datacenters", "getDatacenters", "setDatacenters");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("standalone", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("standalone", "standalone", "getStandalone", "setStandalone");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("clusters", new OptionalType(new SetType(new IdType("ClusterComputeResource"))));
      details = new StructType.FieldNameDetails("clusters", "clusters", "getClusters", "setClusters");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("connection_states", new OptionalType(new SetType(new EnumType("com.vmware.vcenter.host.connection_state", HostTypes.ConnectionState.class))));
      details = new StructType.FieldNameDetails("connection_states", "connectionStates", "getConnectionStates", "setConnectionStates");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.host.filter_spec", fields, HostTypes.FilterSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType summaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("host", new IdType("HostSystem"));
      details = new StructType.FieldNameDetails("host", "host", "getHost", "setHost");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("connection_state", new EnumType("com.vmware.vcenter.host.connection_state", HostTypes.ConnectionState.class));
      details = new StructType.FieldNameDetails("connection_state", "connectionState", "getConnectionState", "setConnectionState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("power_state", new OptionalType(new EnumType("com.vmware.vcenter.host.power_state", HostTypes.PowerState.class)));
      details = new StructType.FieldNameDetails("power_state", "powerState", "getPowerState", "setPowerState");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("CONNECTED", Arrays.asList(new UnionValidator.FieldData("power_state", false)));
      caseFields.put("DISCONNECTED", Arrays.asList());
      caseFields.put("NOT_RESPONDING", Arrays.asList());
      validators.add(new UnionValidator("connection_state", caseFields));
      return new StructType("com.vmware.vcenter.host.summary", fields, HostTypes.Summary.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return HostDefinitions.createSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __createDefInit() {
      OperationDef operationDef = new OperationDef("create", "/vcenter/host", "POST", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("host", new IdType("HostSystem"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __deleteDefInit() {
      OperationDef operationDef = new OperationDef("delete", "/vcenter/host/{host}", "DELETE", (String)null, (String)null);
      operationDef.registerPathVariable("host", "host");
      return operationDef;
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("filter", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return HostDefinitions.filterSpec;
         }
      }));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/vcenter/host", "GET", (String)null, (String)null);
      return operationDef;
   }

   private static StructType __connectInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("host", new IdType("HostSystem"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __connectDefInit() {
      OperationDef operationDef = new OperationDef("connect", "/vcenter/host/{host}/connect", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("host", "host");
      return operationDef;
   }

   private static StructType __disconnectInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("host", new IdType("HostSystem"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __disconnectDefInit() {
      OperationDef operationDef = new OperationDef("disconnect", "/vcenter/host/{host}/disconnect", "POST", (String)null, (String)null);
      operationDef.registerPathVariable("host", "host");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__createDef, __deleteDef, __listDef, __connectDef, __disconnectDef);
   }
}
