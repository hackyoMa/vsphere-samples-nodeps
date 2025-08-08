package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.bindings.type.ErrorType;
import com.vmware.vapi.bindings.type.StructType;
import com.vmware.vapi.bindings.type.Type;
import com.vmware.vapi.internal.bindings.convert.NameToTypeResolver;
import com.vmware.vapi.util.StructTypeUtil;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.apache.commons.lang.Validate;

public final class MapBasedNameToTypeResolver implements NameToTypeResolver {
   public static final Map<String, StructType> STANDARD_ERRORS;
   private final Map<String, StructType> typeMap;

   public MapBasedNameToTypeResolver(Map<String, StructType> typeMap) {
      Validate.notNull(typeMap);
      Validate.noNullElements((Collection)typeMap.keySet());
      Validate.noNullElements(typeMap.values());
      this.typeMap = Collections.unmodifiableMap(typeMap);
   }

   public Type resolve(String name) {
      Validate.notEmpty(name);
      return (Type)this.typeMap.get(name);
   }

   public static Map<String, StructType> augmentWithStandardErrors(Set<ErrorType> typeSet) {
      if (typeSet != null && !typeSet.isEmpty()) {
         Map<String, StructType> errorTypeMap = new HashMap();
         errorTypeMap.putAll(STANDARD_ERRORS);
         errorTypeMap.putAll(toMap(typeSet));
         return errorTypeMap;
      } else {
         return STANDARD_ERRORS;
      }
   }

   private static Map<String, StructType> toMap(Set<ErrorType> typeSet) {
      Map<String, StructType> typeMap = new HashMap();
      Iterator i$ = typeSet.iterator();

      while(i$.hasNext()) {
         ErrorType t = (ErrorType)i$.next();
         typeMap.put(t.getName(), t);
      }

      return typeMap;
   }

   static {
      Map<String, StructType> typeMap = new HashMap();
      StructTypeUtil.populateCanonicalNameToStructTypeMap(typeMap);
      Map<String, StructType> errorMap = new HashMap();
      Iterator i$ = typeMap.entrySet().iterator();

      while(i$.hasNext()) {
         Entry<String, StructType> e = (Entry)i$.next();
         if (((String)e.getKey()).startsWith("com.vmware.vapi.std.errors")) {
            errorMap.put(e.getKey(), e.getValue());
         }
      }

      STANDARD_ERRORS = Collections.unmodifiableMap(errorMap);
   }
}
