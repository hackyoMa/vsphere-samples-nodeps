package com.vmware.vcenter.inventory;

import com.vmware.vapi.bindings.type.IdType;
import com.vmware.vapi.bindings.type.ListType;
import com.vmware.vapi.bindings.type.MapType;
import com.vmware.vapi.bindings.type.OptionalType;
import com.vmware.vapi.bindings.type.StringType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.bindings.type.TypeReference;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.bindings.IsOneOfValidator;
import com.vmware.vapi.internal.data.ConstraintValidator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class NetworkDefinitions {
   public static final StructType info = infoInit();
   public static final StructType __findInput = __findInputInit();
   public static final Type __findOutput = new MapType(new IdType("Network"), new OptionalType(new TypeReference<StructType>() {
      public StructType resolve() {
         return NetworkDefinitions.info;
      }
   }));

   private static StructType infoInit() {
      StructType.FieldNameDetails details = null;
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new LinkedHashMap();
      Map<String, StructType.FieldNameDetails> fieldNameDetails = new HashMap();
      fields.put("type", new StringType());
      details = new StructType.FieldNameDetails("type", "type", "getType", "setType");
      fieldNameDetails.put(details.getCanonicalName(), details);
      validators = new ArrayList(1);
      validators.add(new IsOneOfValidator("type", new String[]{"Network", "DistributedVirtualPortgroup", "OpaqueNetwork"}));
      return new StructType("com.vmware.vcenter.inventory.network.info", fields, NetworkTypes.Info.class, validators, false, (List)null, fieldNameDetails);
   }

   private static StructType __findInputInit() {
      List<ConstraintValidator> validators = null;
      Map<String, Type> fields = new HashMap();
      fields.put("networks", new ListType(new IdType("Network")));
      return new StructType("operation-input", fields, StructValue.class, (List)validators, false, (List)null, (Map)null);
   }
}
