package com.vmware.vapi.core;

public class InterfaceIdentifier {
   private String iface;

   public InterfaceIdentifier(String iface) {
      if (iface == null) {
         throw new NullPointerException("iface must be not null");
      } else {
         this.iface = iface;
      }
   }

   public String getName() {
      return this.iface;
   }

   public boolean equals(Object o) {
      if (o instanceof InterfaceIdentifier) {
         InterfaceIdentifier tmp = (InterfaceIdentifier)o;
         return this.iface.equals(tmp.iface);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return this.iface.hashCode();
   }

   public String toString() {
      return this.iface;
   }
}
