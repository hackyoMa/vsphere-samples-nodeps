package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidPropertyFault",
   targetNamespace = "urn:vim25"
)
public class InvalidPropertyFaultMsg extends Exception {
   private InvalidProperty faultInfo;

   public InvalidPropertyFaultMsg(String var1, InvalidProperty var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidPropertyFaultMsg(String var1, InvalidProperty var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidProperty getFaultInfo() {
      return this.faultInfo;
   }
}
