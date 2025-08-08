package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidTypeFault",
   targetNamespace = "urn:vim25"
)
public class InvalidTypeFaultMsg extends Exception {
   private InvalidType faultInfo;

   public InvalidTypeFaultMsg(String var1, InvalidType var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidTypeFaultMsg(String var1, InvalidType var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidType getFaultInfo() {
      return this.faultInfo;
   }
}
