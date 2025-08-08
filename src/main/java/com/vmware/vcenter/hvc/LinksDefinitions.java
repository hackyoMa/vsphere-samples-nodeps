package com.vmware.vcenter.hvc;

import com.vmware.vapi.bindings.type.IdType;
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
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LinksDefinitions {
   public static final StructType summary = summaryInit();
   public static final StructType createSpec = createSpecInit();
   public static final StructType certificateInfo = certificateInfoInit();
   public static final StructType __createInput = __createInputInit();
   public static final Type __createOutput = new IdType("com.vmware.vcenter.hvc.Links");
   public static final OperationDef __createDef = __createDefInit();
   public static final StructType __deleteInput = __deleteInputInit();
   public static final Type __deleteOutput = new VoidType();
   public static final OperationDef __deleteDef = __deleteDefInit();
   public static final StructType __listInput = __listInputInit();
   public static final Type __listOutput = new ListType(new TypeReference<StructType>() {
      public StructType resolve() {
         return LinksDefinitions.summary;
      }
   });
   public static final OperationDef __listDef = __listDefInit();
   public static final List<OperationDef> __operationDefs;

   private static StructType summaryInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("link", new IdType("com.vmware.vcenter.hvc.Links"));
      details = new StructType.FieldNameDetails("link", "link", "getLink", "setLink");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("display_name", new StringType());
      details = new StructType.FieldNameDetails("display_name", "displayName", "getDisplayName", "setDisplayName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.hvc.links.summary", fields, LinksTypes.Summary.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType createSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("psc_hostname", new StringType());
      details = new StructType.FieldNameDetails("psc_hostname", "pscHostname", "getPscHostname", "setPscHostname");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("port", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("port", "port", "getPort", "setPort");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("domain_name", new StringType());
      details = new StructType.FieldNameDetails("domain_name", "domainName", "getDomainName", "setDomainName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("username", new StringType());
      details = new StructType.FieldNameDetails("username", "username", "getUsername", "setUsername");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("password", new SecretType());
      details = new StructType.FieldNameDetails("password", "password", "getPassword", "setPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ssl_thumbprint", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("ssl_thumbprint", "sslThumbprint", "getSslThumbprint", "setSslThumbprint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("admin_groups", new OptionalType(new SetType(new StringType())));
      details = new StructType.FieldNameDetails("admin_groups", "adminGroups", "getAdminGroups", "setAdminGroups");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.hvc.links.create_spec", fields, LinksTypes.CreateSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType certificateInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("ssl_thumbprint", new StringType());
      details = new StructType.FieldNameDetails("ssl_thumbprint", "sslThumbprint", "getSslThumbprint", "setSslThumbprint");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.hvc.links.certificate_info", fields, LinksTypes.CertificateInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __createInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("spec", new TypeReference<StructType>() {
         public StructType resolve() {
            return LinksDefinitions.createSpec;
         }
      });
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __createDefInit() {
      OperationDef operationDef = new OperationDef("create", "/hvc/links", "POST", "application/json", "application/json");
      return operationDef;
   }

   private static StructType __deleteInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("link", new IdType("com.vmware.vcenter.hvc.Links"));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __deleteDefInit() {
      OperationDef operationDef = new OperationDef("delete", "/hvc/links/{link_id}", "DELETE", "application/json", "application/json");
      operationDef.registerPathVariable("link_id", "link");
      return operationDef;
   }

   private static StructType __listInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }

   private static OperationDef __listDefInit() {
      OperationDef operationDef = new OperationDef("list", "/hvc/links", "GET", "application/json", "application/json");
      return operationDef;
   }

   static {
      __operationDefs = Arrays.asList(__createDef, __deleteDef, __listDef);
   }
}
