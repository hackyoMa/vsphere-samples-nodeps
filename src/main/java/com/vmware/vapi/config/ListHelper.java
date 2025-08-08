package com.vmware.vapi.config;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ListHelper {
   public static <T> List<T> join(List<List<T>> lists) {
      List<T> result = new LinkedList();
      Iterator i$ = lists.iterator();

      while(i$.hasNext()) {
         List<T> t = (List)i$.next();
         result.addAll(t);
      }

      return result;
   }
}
