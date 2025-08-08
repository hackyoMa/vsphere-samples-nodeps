package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "IscsiFaultVnicHasMultipleUplinksFault",
   targetNamespace = "urn:vim25"
)
public class IscsiFaultVnicHasMultipleUplinksFaultMsg extends Exception {
   private IscsiFaultVnicHasMultipleUplinks faultInfo;

   public IscsiFaultVnicHasMultipleUplinksFaultMsg(String var1, IscsiFaultVnicHasMultipleUplinks var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicHasMultipleUplinksFaultMsg(String var1, IscsiFaultVnicHasMultipleUplinks var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicHasMultipleUplinks getFaultInfo() {
      return this.faultInfo;
   }
}
