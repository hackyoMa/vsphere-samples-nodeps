package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "IscsiFaultVnicNotBoundFault",
   targetNamespace = "urn:vim25"
)
public class IscsiFaultVnicNotBoundFaultMsg extends Exception {
   private IscsiFaultVnicNotBound faultInfo;

   public IscsiFaultVnicNotBoundFaultMsg(String var1, IscsiFaultVnicNotBound var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicNotBoundFaultMsg(String var1, IscsiFaultVnicNotBound var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicNotBound getFaultInfo() {
      return this.faultInfo;
   }
}
