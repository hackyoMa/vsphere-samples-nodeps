package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidStateFault",
   targetNamespace = "urn:vim25"
)
public class InvalidStateFaultMsg extends Exception {
   private InvalidState faultInfo;

   public InvalidStateFaultMsg(String var1, InvalidState var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidStateFaultMsg(String var1, InvalidState var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidState getFaultInfo() {
      return this.faultInfo;
   }
}
