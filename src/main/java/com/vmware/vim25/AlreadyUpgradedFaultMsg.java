package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "AlreadyUpgradedFault",
   targetNamespace = "urn:vim25"
)
public class AlreadyUpgradedFaultMsg extends Exception {
   private AlreadyUpgraded faultInfo;

   public AlreadyUpgradedFaultMsg(String var1, AlreadyUpgraded var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public AlreadyUpgradedFaultMsg(String var1, AlreadyUpgraded var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public AlreadyUpgraded getFaultInfo() {
      return this.faultInfo;
   }
}
