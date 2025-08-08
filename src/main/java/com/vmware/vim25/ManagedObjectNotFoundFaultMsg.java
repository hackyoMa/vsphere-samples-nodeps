package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "ManagedObjectNotFoundFault",
   targetNamespace = "urn:vim25"
)
public class ManagedObjectNotFoundFaultMsg extends Exception {
   private ManagedObjectNotFound faultInfo;

   public ManagedObjectNotFoundFaultMsg(String var1, ManagedObjectNotFound var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public ManagedObjectNotFoundFaultMsg(String var1, ManagedObjectNotFound var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public ManagedObjectNotFound getFaultInfo() {
      return this.faultInfo;
   }
}
