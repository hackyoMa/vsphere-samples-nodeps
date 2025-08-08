package com.vmware.vcenter.ovf;

import com.vmware.vapi.bindings.type.BooleanType;
import com.vmware.vapi.bindings.type.DynamicStructType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.IntegerType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.internal.bindings.HasFieldsOfValidator;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType certificateParams = certificateParamsInit();
   public static final StructType deploymentOption = deploymentOptionInit();
   public static final StructType deploymentOptionParams = deploymentOptionParamsInit();
   public static final StructType extraConfig = extraConfigInit();
   public static final StructType extraConfigParams = extraConfigParamsInit();
   public static final StructType ipAllocationParams = ipAllocationParamsInit();
   public static final StructType ovfMessage = ovfMessageInit();
   public static final StructType parseIssue = parseIssueInit();
   public static final StructType ovfError = ovfErrorInit();
   public static final StructType ovfWarning = ovfWarningInit();
   public static final StructType ovfInfo = ovfInfoInit();
   public static final StructType ovfParams = ovfParamsInit();
   public static final StructType property = propertyInit();
   public static final StructType propertyParams = propertyParamsInit();
   public static final StructType scaleOutGroup = scaleOutGroupInit();
   public static final StructType scaleOutParams = scaleOutParamsInit();
   public static final StructType sizeParams = sizeParamsInit();
   public static final StructType unknownSection = unknownSectionInit();
   public static final StructType unknownSectionParams = unknownSectionParamsInit();
   public static final StructType vcenterExtensionParams = vcenterExtensionParamsInit();

   private static StructType certificateParamsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("issuer", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("issuer", "issuer", "getIssuer", "setIssuer");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("subject", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("subject", "subject", "getSubject", "setSubject");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("is_valid", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("is_valid", "isValid", "getIsValid", "setIsValid");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("is_self_signed", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("is_self_signed", "isSelfSigned", "getIsSelfSigned", "setIsSelfSigned");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("x509", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("x509", "x509", "getX509", "setX509");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.certificate_params", fields, CertificateParams.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType deploymentOptionInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("key", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("key", "key", "getKey", "setKey");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("label", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("label", "label", "getLabel", "setLabel");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("default_choice", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("default_choice", "defaultChoice", "getDefaultChoice", "setDefaultChoice");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.deployment_option", fields, DeploymentOption.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType deploymentOptionParamsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("deployment_options", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.deploymentOption;
         }
      })));
      details = new StructType.FieldNameDetails("deployment_options", "deploymentOptions", "getDeploymentOptions", "setDeploymentOptions");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("selected_key", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("selected_key", "selectedKey", "getSelectedKey", "setSelectedKey");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.deployment_option_params", fields, DeploymentOptionParams.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType extraConfigInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("key", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("key", "key", "getKey", "setKey");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("value", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("value", "value", "getValue", "setValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("virtual_system_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("virtual_system_id", "virtualSystemId", "getVirtualSystemId", "setVirtualSystemId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.extra_config", fields, ExtraConfig.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType extraConfigParamsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("extra_configs", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.extraConfig;
         }
      })));
      details = new StructType.FieldNameDetails("extra_configs", "extraConfigs", "getExtraConfigs", "setExtraConfigs");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("exclude_keys", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("exclude_keys", "excludeKeys", "getExcludeKeys", "setExcludeKeys");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("include_keys", new OptionalType(new ListType(new StringType())));
      details = new StructType.FieldNameDetails("include_keys", "includeKeys", "getIncludeKeys", "setIncludeKeys");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.extra_config_params", fields, ExtraConfigParams.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ipAllocationParamsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("supported_allocation_scheme", new OptionalType(new ListType(new EnumType("com.vmware.vcenter.ovf.ip_allocation_params.ip_allocation_scheme", IpAllocationParams.IpAllocationScheme.class))));
      details = new StructType.FieldNameDetails("supported_allocation_scheme", "supportedAllocationScheme", "getSupportedAllocationScheme", "setSupportedAllocationScheme");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("supported_ip_allocation_policy", new OptionalType(new ListType(new EnumType("com.vmware.vcenter.ovf.ip_allocation_params.ip_allocation_policy", IpAllocationParams.IpAllocationPolicy.class))));
      details = new StructType.FieldNameDetails("supported_ip_allocation_policy", "supportedIpAllocationPolicy", "getSupportedIpAllocationPolicy", "setSupportedIpAllocationPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ip_allocation_policy", new OptionalType(new EnumType("com.vmware.vcenter.ovf.ip_allocation_params.ip_allocation_policy", IpAllocationParams.IpAllocationPolicy.class)));
      details = new StructType.FieldNameDetails("ip_allocation_policy", "ipAllocationPolicy", "getIpAllocationPolicy", "setIpAllocationPolicy");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("supported_ip_protocol", new OptionalType(new ListType(new EnumType("com.vmware.vcenter.ovf.ip_allocation_params.ip_protocol", IpAllocationParams.IpProtocol.class))));
      details = new StructType.FieldNameDetails("supported_ip_protocol", "supportedIpProtocol", "getSupportedIpProtocol", "setSupportedIpProtocol");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ip_protocol", new OptionalType(new EnumType("com.vmware.vcenter.ovf.ip_allocation_params.ip_protocol", IpAllocationParams.IpProtocol.class)));
      details = new StructType.FieldNameDetails("ip_protocol", "ipProtocol", "getIpProtocol", "setIpProtocol");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.ip_allocation_params", fields, IpAllocationParams.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ovfMessageInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("category", new EnumType("com.vmware.vcenter.ovf.ovf_message.category", OvfMessage.Category.class));
      details = new StructType.FieldNameDetails("category", "category", "getCategory", "setCategory");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("issues", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.parseIssue;
         }
      })));
      details = new StructType.FieldNameDetails("issues", "issues", "getIssues", "setIssues");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("value", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("value", "value", "getValue", "setValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("message", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("message", "message", "getMessage", "setMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error", new OptionalType(new DynamicStructType(Arrays.asList(new HasFieldsOfValidator(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      })))));
      details = new StructType.FieldNameDetails("error", "error", "getError", "setError");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("VALIDATION", Arrays.asList(new UnionValidator.FieldData("issues", false)));
      caseFields.put("INPUT", Arrays.asList(new UnionValidator.FieldData("name", false), new UnionValidator.FieldData("value", false), new UnionValidator.FieldData("message", false)));
      caseFields.put("SERVER", Arrays.asList(new UnionValidator.FieldData("error", false)));
      validators.add(new UnionValidator("category", caseFields));
      return new StructType("com.vmware.vcenter.ovf.ovf_message", fields, OvfMessage.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType parseIssueInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("category", new EnumType("com.vmware.vcenter.ovf.parse_issue.category", ParseIssue.Category.class));
      details = new StructType.FieldNameDetails("category", "category", "getCategory", "setCategory");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("file", new StringType());
      details = new StructType.FieldNameDetails("file", "file", "getFile", "setFile");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("line_number", new IntegerType());
      details = new StructType.FieldNameDetails("line_number", "lineNumber", "getLineNumber", "setLineNumber");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("column_number", new IntegerType());
      details = new StructType.FieldNameDetails("column_number", "columnNumber", "getColumnNumber", "setColumnNumber");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("message", new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      });
      details = new StructType.FieldNameDetails("message", "message", "getMessage", "setMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.parse_issue", fields, ParseIssue.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ovfErrorInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("category", new EnumType("com.vmware.vcenter.ovf.ovf_message.category", OvfMessage.Category.class));
      details = new StructType.FieldNameDetails("category", "category", "getCategory", "setCategory");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("issues", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.parseIssue;
         }
      })));
      details = new StructType.FieldNameDetails("issues", "issues", "getIssues", "setIssues");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("value", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("value", "value", "getValue", "setValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("message", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("message", "message", "getMessage", "setMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error", new OptionalType(new DynamicStructType(Arrays.asList(new HasFieldsOfValidator(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      })))));
      details = new StructType.FieldNameDetails("error", "error", "getError", "setError");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("VALIDATION", Arrays.asList(new UnionValidator.FieldData("issues", false)));
      caseFields.put("INPUT", Arrays.asList(new UnionValidator.FieldData("name", false), new UnionValidator.FieldData("value", false), new UnionValidator.FieldData("message", false)));
      caseFields.put("SERVER", Arrays.asList(new UnionValidator.FieldData("error", false)));
      validators.add(new UnionValidator("category", caseFields));
      return new StructType("com.vmware.vcenter.ovf.ovf_error", fields, OvfError.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ovfWarningInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("category", new EnumType("com.vmware.vcenter.ovf.ovf_message.category", OvfMessage.Category.class));
      details = new StructType.FieldNameDetails("category", "category", "getCategory", "setCategory");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("issues", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.parseIssue;
         }
      })));
      details = new StructType.FieldNameDetails("issues", "issues", "getIssues", "setIssues");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("value", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("value", "value", "getValue", "setValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("message", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("message", "message", "getMessage", "setMessage");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error", new OptionalType(new DynamicStructType(Arrays.asList(new HasFieldsOfValidator(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.errors.StructDefinitions.error;
         }
      })))));
      details = new StructType.FieldNameDetails("error", "error", "getError", "setError");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("VALIDATION", Arrays.asList(new UnionValidator.FieldData("issues", false)));
      caseFields.put("INPUT", Arrays.asList(new UnionValidator.FieldData("name", false), new UnionValidator.FieldData("value", false), new UnionValidator.FieldData("message", false)));
      caseFields.put("SERVER", Arrays.asList(new UnionValidator.FieldData("error", false)));
      validators.add(new UnionValidator("category", caseFields));
      return new StructType("com.vmware.vcenter.ovf.ovf_warning", fields, OvfWarning.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ovfInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("messages", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return com.vmware.vapi.std.StructDefinitions.localizableMessage;
         }
      }));
      details = new StructType.FieldNameDetails("messages", "messages", "getMessages", "setMessages");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.ovf_info", fields, OvfInfo.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType ovfParamsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.ovf_params", fields, OvfParams.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType propertyInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("class_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("class_id", "classId", "getClassId", "setClassId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("instance_id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("instance_id", "instanceId", "getInstanceId", "setInstanceId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("category", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("category", "category", "getCategory", "setCategory");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("ui_optional", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("ui_optional", "uiOptional", "getUiOptional", "setUiOptional");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("label", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("label", "label", "getLabel", "setLabel");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("value", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("value", "value", "getValue", "setValue");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.property", fields, Property.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType propertyParamsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("properties", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.property;
         }
      })));
      details = new StructType.FieldNameDetails("properties", "properties", "getProperties", "setProperties");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.property_params", fields, PropertyParams.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType scaleOutGroupInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("id", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("id", "id", "getId", "setId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("description", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("instance_count", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("instance_count", "instanceCount", "getInstanceCount", "setInstanceCount");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("minimum_instance_count", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("minimum_instance_count", "minimumInstanceCount", "getMinimumInstanceCount", "setMinimumInstanceCount");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("maximum_instance_count", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("maximum_instance_count", "maximumInstanceCount", "getMaximumInstanceCount", "setMaximumInstanceCount");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.scale_out_group", fields, ScaleOutGroup.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType scaleOutParamsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("groups", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.scaleOutGroup;
         }
      })));
      details = new StructType.FieldNameDetails("groups", "groups", "getGroups", "setGroups");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.scale_out_params", fields, ScaleOutParams.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sizeParamsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("approximate_download_size", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("approximate_download_size", "approximateDownloadSize", "getApproximateDownloadSize", "setApproximateDownloadSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("approximate_flat_deployment_size", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("approximate_flat_deployment_size", "approximateFlatDeploymentSize", "getApproximateFlatDeploymentSize", "setApproximateFlatDeploymentSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("approximate_sparse_deployment_size", new OptionalType(new IntegerType()));
      details = new StructType.FieldNameDetails("approximate_sparse_deployment_size", "approximateSparseDeploymentSize", "getApproximateSparseDeploymentSize", "setApproximateSparseDeploymentSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("variable_disk_size", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("variable_disk_size", "variableDiskSize", "getVariableDiskSize", "setVariableDiskSize");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.size_params", fields, SizeParams.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType unknownSectionInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("tag", new StringType());
      details = new StructType.FieldNameDetails("tag", "tag", "getTag", "setTag");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("info", new StringType());
      details = new StructType.FieldNameDetails("info", "info", "getInfo", "setInfo");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.unknown_section", fields, UnknownSection.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType unknownSectionParamsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("unknown_sections", new OptionalType(new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.unknownSection;
         }
      })));
      details = new StructType.FieldNameDetails("unknown_sections", "unknownSections", "getUnknownSections", "setUnknownSections");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.unknown_section_params", fields, UnknownSectionParams.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType vcenterExtensionParamsInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("required", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("required", "required", "getRequired", "setRequired");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("registration_accepted", new OptionalType(new BooleanType()));
      details = new StructType.FieldNameDetails("registration_accepted", "registrationAccepted", "getRegistrationAccepted", "setRegistrationAccepted");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vcenter.ovf.vcenter_extension_params", fields, VcenterExtensionParams.class, (List)validators, false, (List)null, fieldNameDetails);
   }
}
