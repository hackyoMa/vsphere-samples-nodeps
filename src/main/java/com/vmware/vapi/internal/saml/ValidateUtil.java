package com.vmware.vapi.internal.saml;

import java.lang.reflect.Array;
import java.util.Collection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ValidateUtil {
   public static void validateNotNull(Object fieldValue, String fieldName) {
      if (fieldValue == null) {
         logAndThrow(String.format("'%s' value should not be NULL", fieldName));
      }

   }

   public static boolean isEmpty(Object obj) {
      if (obj == null) {
         return true;
      } else if (obj.getClass().equals(String.class)) {
         return ((String)obj).isEmpty();
      } else if (obj.getClass().isArray()) {
         return Array.getLength(obj) == 0;
      } else if (obj instanceof Collection) {
         return ((Collection)obj).isEmpty();
      } else {
         String message = "String, java.lang.Array or java.util.Collection expected but " + obj.getClass().getName() + " was found ";
         getLog().error(message);
         throw new IllegalArgumentException(message);
      }
   }

   public static void validateNotEmpty(Object fieldValue, String fieldName) {
      if (isEmpty(fieldValue)) {
         logAndThrow(String.format("'%s' value should not be empty", fieldName));
      }

   }

   private static void logAndThrow(String msg) {
      getLog().error(msg);
      throw new IllegalArgumentException(msg);
   }

   private static Logger getLog() {
      return LoggerFactory.getLogger(ValidateUtil.class);
   }

   private ValidateUtil() {
   }
}
