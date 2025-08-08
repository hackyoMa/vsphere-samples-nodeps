package com.vmware.vapi.config;

import java.util.AbstractList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class MapHelper {
   private static <E> List<E> reversedView(final E[] a) {
      return new AbstractList<E>() {
         public E get(int index) {
            return a[a.length - index - 1];
         }

         public int size() {
            return a.length;
         }
      };
   }

   public <K, V> Map<K, V> mergeMaps(Map<K, V>... maps) {
      Map<K, V> result = new HashMap();
      if (maps != null) {
         Iterator i$ = reversedView(maps).iterator();

         while(i$.hasNext()) {
            Map<K, V> map = (Map)i$.next();
            result.putAll(map);
         }
      }

      return result;
   }
}
