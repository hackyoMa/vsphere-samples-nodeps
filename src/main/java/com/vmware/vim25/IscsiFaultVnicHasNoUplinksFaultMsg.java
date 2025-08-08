package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "IscsiFaultVnicHasNoUplinksFault",
   targetNamespace = "urn:vim25"
)
public class IscsiFaultVnicHasNoUplinksFaultMsg extends Exception {
   private IscsiFaultVnicHasNoUplinks faultInfo;

   public IscsiFaultVnicHasNoUplinksFaultMsg(String var1, IscsiFaultVnicHasNoUplinks var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicHasNoUplinksFaultMsg(String var1, IscsiFaultVnicHasNoUplinks var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicHasNoUplinks getFaultInfo() {
      return this.faultInfo;
   }
}
