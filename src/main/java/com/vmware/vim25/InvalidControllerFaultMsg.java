package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidControllerFault",
   targetNamespace = "urn:vim25"
)
public class InvalidControllerFaultMsg extends Exception {
   private InvalidController faultInfo;

   public InvalidControllerFaultMsg(String var1, InvalidController var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidControllerFaultMsg(String var1, InvalidController var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidController getFaultInfo() {
      return this.faultInfo;
   }
}
