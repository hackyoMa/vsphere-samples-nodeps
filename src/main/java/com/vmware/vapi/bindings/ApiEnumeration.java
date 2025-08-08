package com.vmware.vapi.bindings;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang.Validate;

public abstract class ApiEnumeration<E extends ApiEnumeration<E>> implements Serializable {
   private static final long serialVersionUID = 1L;
   private final String name;

   protected ApiEnumeration(String name) {
      Validate.notNull(name);
      this.name = name;
   }

   protected static <T extends ApiEnumeration<T>> Map<String, T> buildNameMap(T[] values) {
      Validate.notNull(values);
      Map<String, T> byName = new HashMap();
      T[] arr$ = values;
      int len$ = values.length;

      for(int i$ = 0; i$ < len$; ++i$) {
         T value = arr$[i$];
         byName.put(value.name(), value);
      }

      return byName;
   }

   public String name() {
      return this.name;
   }

   public boolean equals(Object obj) {
      if (this == obj) {
         return true;
      } else if (!this.getClass().isInstance(obj)) {
         return false;
      } else {
         ApiEnumeration<?> other = (ApiEnumeration)obj;
         return this.name().equals(other.name());
      }
   }

   public int hashCode() {
      return this.name.hashCode();
   }

   public String toString() {
      return this.name();
   }
}
