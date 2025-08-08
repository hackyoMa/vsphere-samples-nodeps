package com.vmware.appliance.recovery.backup;

import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.SecretType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.UriType;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StructDefinitions {
   public static final StructType locationSpec = locationSpecInit();

   private static StructType locationSpecInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("location", new UriType());
      details = new StructType.FieldNameDetails("location", "location", "getLocation", "setLocation");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location_user", new OptionalType(new StringType()));
      details = new StructType.FieldNameDetails("location_user", "locationUser", "getLocationUser", "setLocationUser");
      fieldNameDetails.put(details.getCanonicalName(), details);
      fields.put("location_password", new OptionalType(new SecretType()));
      details = new StructType.FieldNameDetails("location_password", "locationPassword", "getLocationPassword", "setLocationPassword");
      fieldNameDetails.put(details.getCanonicalName(), details);
      return new StructType("com.vmware.appliance.recovery.backup.location_spec", fields, LocationSpec.class, (List)validators, false, (List)null, fieldNameDetails);
   }
}
