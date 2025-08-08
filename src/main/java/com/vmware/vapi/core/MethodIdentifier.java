package com.vmware.vapi.core;

import org.apache.commons.lang.Validate;

public class MethodIdentifier {
   private static final String METHOD_NAME_DELIMITER = ".";
   private InterfaceIdentifier iface;
   private String method;

   public MethodIdentifier(String path) {
      Validate.notNull(path);
      int index = path.lastIndexOf(".");
      if (index == 0) {
         this.iface = new InterfaceIdentifier("");
         this.method = "";
      } else if (index > 0) {
         this.iface = new InterfaceIdentifier(path.substring(0, index));
         this.method = path.substring(index + 1);
      } else {
         this.iface = new InterfaceIdentifier("");
         this.method = path;
      }

   }

   public MethodIdentifier(InterfaceIdentifier iface, String method) {
      Validate.notNull(iface);
      Validate.notNull(method);
      this.iface = iface;
      this.method = method;
   }

   public String getName() {
      return this.method;
   }

   public InterfaceIdentifier getInterfaceIdentifier() {
      return this.iface;
   }

   public String getFullyQualifiedName() {
      return this.iface + "." + this.method;
   }

   public boolean equals(Object o) {
      if (!(o instanceof MethodIdentifier)) {
         return false;
      } else {
         MethodIdentifier tmp = (MethodIdentifier)o;
         return this.method.equals(tmp.method) && this.iface.equals(tmp.iface);
      }
   }

   public int hashCode() {
      return this.iface.hashCode() + this.method.hashCode();
   }

   public String toString() {
      return this.iface + "." + this.method;
   }
}
