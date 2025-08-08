package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidLocaleFault",
   targetNamespace = "urn:vim25"
)
public class InvalidLocaleFaultMsg extends Exception {
   private InvalidLocale faultInfo;

   public InvalidLocaleFaultMsg(String var1, InvalidLocale var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidLocaleFaultMsg(String var1, InvalidLocale var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidLocale getFaultInfo() {
      return this.faultInfo;
   }
}
