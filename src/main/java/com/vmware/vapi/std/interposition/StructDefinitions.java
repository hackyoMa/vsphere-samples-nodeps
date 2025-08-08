package com.vmware.vapi.std.interposition;

import com.vmware.vapi.bindings.type.DynamicStructType;
import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.OpaqueType;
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
   public static final StructType invocationRequest = invocationRequestInit();
   public static final StructType invocationResult = invocationResultInit();
   public static final StructType securityPrincipal = securityPrincipalInit();

   private static StructType invocationRequestInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("service_id", new StringType());
      details = new StructType.FieldNameDetails("service_id", "serviceId", "getServiceId", "setServiceId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("operation_id", new StringType());
      details = new StructType.FieldNameDetails("operation_id", "operationId", "getOperationId", "setOperationId");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("operation_input", new OpaqueType());
      details = new StructType.FieldNameDetails("operation_input", "operationInput", "getOperationInput", "setOperationInput");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("user", new OptionalType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.securityPrincipal;
         }
      }));
      details = new StructType.FieldNameDetails("user", "user", "getUser", "setUser");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("groups", new ListType(new TypeReference<StructType>() {
         public StructType resolve() {
            return StructDefinitions.securityPrincipal;
         }
      }));
      details = new StructType.FieldNameDetails("groups", "groups", "getGroups", "setGroups");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.std.interposition.invocation_request", fields, InvocationRequest.class, (List)validators, false, (List)null, fieldNameDetails);
   }

   private static StructType invocationResultInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("result_type", new EnumType("com.vmware.vapi.std.interposition.invocation_result.result_type", InvocationResult.ResultType.class));
      details = new StructType.FieldNameDetails("result_type", "resultType", "getResultType", "setResultType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("output", new OptionalType(new OpaqueType()));
      details = new StructType.FieldNameDetails("output", "output", "getOutput", "setOutput");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("error", new OptionalType(new DynamicStructType()));
      details = new StructType.FieldNameDetails("error", "error", "getError", "setError");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("NORMAL_RESULT", Arrays.asList(new UnionValidator.FieldData("output", false)));
      caseFields.put("ERROR_RESULT", Arrays.asList(new UnionValidator.FieldData("error", false)));
      validators.add(new UnionValidator("result_type", caseFields));
      return new StructType("com.vmware.vapi.std.interposition.invocation_result", fields, InvocationResult.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType securityPrincipalInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("name", new StringType());
      details = new StructType.FieldNameDetails("name", "name", "getName", "setName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("domain", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("domain", "domain", "getDomain", "setDomain");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.vapi.std.interposition.security_principal", fields, SecurityPrincipal.class, (List)validators, false, (List)null, fieldNameDetails);
   }
}
