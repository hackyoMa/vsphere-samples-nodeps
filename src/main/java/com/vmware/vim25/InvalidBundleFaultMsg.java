package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidBundleFault",
   targetNamespace = "urn:vim25"
)
public class InvalidBundleFaultMsg extends Exception {
   private InvalidBundle faultInfo;

   public InvalidBundleFaultMsg(String var1, InvalidBundle var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidBundleFaultMsg(String var1, InvalidBundle var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidBundle getFaultInfo() {
      return this.faultInfo;
   }
}
