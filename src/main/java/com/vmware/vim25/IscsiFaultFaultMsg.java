package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "IscsiFaultFault",
   targetNamespace = "urn:vim25"
)
public class IscsiFaultFaultMsg extends Exception {
   private IscsiFault faultInfo;

   public IscsiFaultFaultMsg(String var1, IscsiFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public IscsiFaultFaultMsg(String var1, IscsiFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public IscsiFault getFaultInfo() {
      return this.faultInfo;
   }
}
