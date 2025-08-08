package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "IscsiFaultVnicIsLastPathFault",
   targetNamespace = "urn:vim25"
)
public class IscsiFaultVnicIsLastPathFaultMsg extends Exception {
   private IscsiFaultVnicIsLastPath faultInfo;

   public IscsiFaultVnicIsLastPathFaultMsg(String var1, IscsiFaultVnicIsLastPath var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicIsLastPathFaultMsg(String var1, IscsiFaultVnicIsLastPath var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public IscsiFaultVnicIsLastPath getFaultInfo() {
      return this.faultInfo;
   }
}
