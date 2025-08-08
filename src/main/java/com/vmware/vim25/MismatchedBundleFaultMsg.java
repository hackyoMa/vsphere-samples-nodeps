package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "MismatchedBundleFault",
   targetNamespace = "urn:vim25"
)
public class MismatchedBundleFaultMsg extends Exception {
   private MismatchedBundle faultInfo;

   public MismatchedBundleFaultMsg(String var1, MismatchedBundle var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public MismatchedBundleFaultMsg(String var1, MismatchedBundle var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public MismatchedBundle getFaultInfo() {
      return this.faultInfo;
   }
}
