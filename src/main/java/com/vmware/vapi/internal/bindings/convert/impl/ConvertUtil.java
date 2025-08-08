package com.vmware.vapi.internal.bindings.convert.impl;

import com.vmware.vapi.bindings.convert.ConverterException;

public final class ConvertUtil {
   public static <T> T narrowType(Object obj, Class<T> expectedClass) {
      if (!expectedClass.isInstance(obj)) {
         String actualType = obj != null ? obj.getClass().getCanonicalName() : "null";
         throw new ConverterException("vapi.bindings.typeconverter.unexpected.java.class", new String[]{expectedClass.getCanonicalName(), actualType});
      } else {
         return expectedClass.cast(obj);
      }
   }
}
