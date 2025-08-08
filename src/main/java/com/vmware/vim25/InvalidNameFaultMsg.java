package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidNameFault",
   targetNamespace = "urn:vim25"
)
public class InvalidNameFaultMsg extends Exception {
   private InvalidName faultInfo;

   public InvalidNameFaultMsg(String var1, InvalidName var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidNameFaultMsg(String var1, InvalidName var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidName getFaultInfo() {
      return this.faultInfo;
   }
}
