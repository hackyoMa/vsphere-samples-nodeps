package com.vmware.cis.util;

import com.vmware.cis.SessionDefinitions;
import com.vmware.cis.task.StructDefinitions;
import com.vmware.vapi.bindings.type.StructType;
import java.util.Map;
import org.apache.commons.lang.Validate;

public final class StructTypeUtil {
   public static void populateCanonicalNameToStructTypeMap(Map<String, StructType> mapping) {
      Validate.notNull(mapping);
      add(mapping, "com.vmware.cis.session.info", SessionDefinitions.info);
      add(mapping, "com.vmware.cis.task.progress", StructDefinitions.progress);
      add(mapping, "com.vmware.cis.task.common_info", StructDefinitions.commonInfo);
      add(mapping, "com.vmware.cis.task.info", StructDefinitions.info);
   }

   private static void add(Map<String, StructType> mapping, String key, StructType structType) {
      if (mapping.containsKey(key)) {
         throw new IllegalArgumentException("Two structures with the same canonical name detected: " + key + ". Unable to populate the map.");
      } else {
         mapping.put(key, structType);
      }
   }
}
