package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "IscsiFaultVnicNotFoundFault",
   targetNamespace = "urn:vim25"
)
public class IscsiFaultVnicNotFoundFaultMsg extends Exception {
   private IscsiFaultVnicNotFound faultInfo;

   public IscsiFaultVnicNotFoundFaultMsg(String var1, IscsiFaultVnicNotFound var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicNotFoundFaultMsg(String var1, IscsiFaultVnicNotFound var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicNotFound getFaultInfo() {
      return this.faultInfo;
   }
}
