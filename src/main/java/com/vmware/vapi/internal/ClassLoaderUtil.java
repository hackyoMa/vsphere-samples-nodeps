package com.vmware.vapi.internal;

public class ClassLoaderUtil {
   public static ClassLoader getServiceClassLoader() {
      ClassLoader loader = Thread.currentThread().getContextClassLoader();
      if (loader == null) {
         loader = ClassLoaderUtil.class.getClassLoader();
      }

      return loader;
   }
}
