package com.vmware.vapi.metadata;

import com.vmware.vapi.bindings.type.EnumType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.UriType;
import com.vmware.vapi.internal.data.ConstraintValidator;
import com.vmware.vapi.internal.data.UnionValidator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType sourceCreateSpec = sourceCreateSpecInit();
   public static final StructType sourceInfo = sourceInfoInit();

   private static StructType sourceCreateSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("description", new StringType());
      details = new StructType.FieldNameDetails("description", "description", "getDescription", "setDescription");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("type", new EnumType("com.vmware.vapi.metadata.source_type", SourceType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("filepath", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("filepath", "filepath", "getFilepath", "setFilepath");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("address", new OptionalType(new UriType()));
      details = new StructType.FieldNameDetails("address", "address", "getAddress", "setAddress");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("FILE", Arrays.asList(new UnionValidator.FieldData("filepath", false)));
      caseFields.put("REMOTE", Arrays.asList(new UnionValidator.FieldData("address", false)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vapi.metadata.source_create_spec", fields, SourceCreateSpec.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType sourceInfoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, List<UnionValidator.FieldData>> caseFields = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new EnumType("com.vmware.vapi.metadata.source_type", SourceType.class));
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("file_name", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("file_name", "fileName", "getFileName", "setFileName");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("remote_addr", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("remote_addr", "remoteAddr", "getRemoteAddr", "setRemoteAddr");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("msg_protocol", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("msg_protocol", "msgProtocol", "getMsgProtocol", "setMsgProtocol");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      caseFields = new HashMap();
      caseFields.put("FILE", Arrays.asList(new UnionValidator.FieldData("file_name", false)));
      caseFields.put("REMOTE", Arrays.asList(new UnionValidator.FieldData("remote_addr", false), new UnionValidator.FieldData("msg_protocol", false)));
      validators.add(new UnionValidator("type", caseFields));
      return new StructType("com.vmware.vapi.metadata.source_info", fields, SourceInfo.class, validators, false, (List)null, fieldNameDetails);
   }
}
