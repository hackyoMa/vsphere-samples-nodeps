package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "IscsiFaultVnicHasWrongUplinkFault",
   targetNamespace = "urn:vim25"
)
public class IscsiFaultVnicHasWrongUplinkFaultMsg extends Exception {
   private IscsiFaultVnicHasWrongUplink faultInfo;

   public IscsiFaultVnicHasWrongUplinkFaultMsg(String var1, IscsiFaultVnicHasWrongUplink var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicHasWrongUplinkFaultMsg(String var1, IscsiFaultVnicHasWrongUplink var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicHasWrongUplink getFaultInfo() {
      return this.faultInfo;
   }
}
