package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidDatastoreFault",
   targetNamespace = "urn:vim25"
)
public class InvalidDatastoreFaultMsg extends Exception {
   private InvalidDatastore faultInfo;

   public InvalidDatastoreFaultMsg(String var1, InvalidDatastore var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidDatastoreFaultMsg(String var1, InvalidDatastore var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidDatastore getFaultInfo() {
      return this.faultInfo;
   }
}
