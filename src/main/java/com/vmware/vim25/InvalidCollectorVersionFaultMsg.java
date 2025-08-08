package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidCollectorVersionFault",
   targetNamespace = "urn:vim25"
)
public class InvalidCollectorVersionFaultMsg extends Exception {
   private InvalidCollectorVersion faultInfo;

   public InvalidCollectorVersionFaultMsg(String var1, InvalidCollectorVersion var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidCollectorVersionFaultMsg(String var1, InvalidCollectorVersion var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidCollectorVersion getFaultInfo() {
      return this.faultInfo;
   }
}
