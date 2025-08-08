package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "RemoveFailedFault",
   targetNamespace = "urn:vim25"
)
public class RemoveFailedFaultMsg extends Exception {
   private RemoveFailed faultInfo;

   public RemoveFailedFaultMsg(String var1, RemoveFailed var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public RemoveFailedFaultMsg(String var1, RemoveFailed var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public RemoveFailed getFaultInfo() {
      return this.faultInfo;
   }
}
