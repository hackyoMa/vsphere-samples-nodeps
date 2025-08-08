package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidPrivilegeFault",
   targetNamespace = "urn:vim25"
)
public class InvalidPrivilegeFaultMsg extends Exception {
   private InvalidPrivilege faultInfo;

   public InvalidPrivilegeFaultMsg(String var1, InvalidPrivilege var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidPrivilegeFaultMsg(String var1, InvalidPrivilege var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidPrivilege getFaultInfo() {
      return this.faultInfo;
   }
}
