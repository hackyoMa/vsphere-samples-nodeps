package com.vmware.vapi.bindings.convert.impl;

public final class JavaBeanAdapter {
   private static String capitalize(String s) {
      if (s != null && s.length() >= 1) {
         char firstChar = s.charAt(0);
         return Character.isUpperCase(firstChar) ? s : Character.toUpperCase(firstChar) + s.substring(1);
      } else {
         return s;
      }
   }

   public static String underscoreToCamelCase(String s) {
      if (s != null && !s.isEmpty()) {
         String[] words = s.split("_");
         StringBuilder result = new StringBuilder();

         for(int i = 0; i < words.length; ++i) {
            if (words[i].isEmpty()) {
               result.append('_');
            } else if (i == 0 && words[i].length() == 1 && words.length > 1) {
               result.append(words[i]);
            } else {
               result.append(capitalize(words[i]));
            }
         }

         return result.toString();
      } else {
         return s;
      }
   }
}
