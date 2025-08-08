package com.vmware.vapi.internal.protocol.server.rpc.http.util;

public class StringUtil {
   private StringUtil() {
   }

   public static String join(Object[] array, String separator) {
      if (array == null) {
         return null;
      } else {
         if (separator == null) {
            separator = "";
         }

         StringBuffer buf = new StringBuffer();

         for(int i = 0; i < array.length; ++i) {
            if (i > 0) {
               buf.append(separator);
            }

            if (array[i] != null) {
               buf.append(array[i]);
            }
         }

         return buf.toString();
      }
   }
}
