package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "IscsiFaultVnicAlreadyBoundFault",
   targetNamespace = "urn:vim25"
)
public class IscsiFaultVnicAlreadyBoundFaultMsg extends Exception {
   private IscsiFaultVnicAlreadyBound faultInfo;

   public IscsiFaultVnicAlreadyBoundFaultMsg(String var1, IscsiFaultVnicAlreadyBound var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicAlreadyBoundFaultMsg(String var1, IscsiFaultVnicAlreadyBound var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicAlreadyBound getFaultInfo() {
      return this.faultInfo;
   }
}
