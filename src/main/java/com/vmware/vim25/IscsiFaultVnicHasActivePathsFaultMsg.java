package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "IscsiFaultVnicHasActivePathsFault",
   targetNamespace = "urn:vim25"
)
public class IscsiFaultVnicHasActivePathsFaultMsg extends Exception {
   private IscsiFaultVnicHasActivePaths faultInfo;

   public IscsiFaultVnicHasActivePathsFaultMsg(String var1, IscsiFaultVnicHasActivePaths var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicHasActivePathsFaultMsg(String var1, IscsiFaultVnicHasActivePaths var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicHasActivePaths getFaultInfo() {
      return this.faultInfo;
   }
}
