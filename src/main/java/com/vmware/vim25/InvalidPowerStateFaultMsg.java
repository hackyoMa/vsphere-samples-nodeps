package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidPowerStateFault",
   targetNamespace = "urn:vim25"
)
public class InvalidPowerStateFaultMsg extends Exception {
   private InvalidPowerState faultInfo;

   public InvalidPowerStateFaultMsg(String var1, InvalidPowerState var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidPowerStateFaultMsg(String var1, InvalidPowerState var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidPowerState getFaultInfo() {
      return this.faultInfo;
   }
}
