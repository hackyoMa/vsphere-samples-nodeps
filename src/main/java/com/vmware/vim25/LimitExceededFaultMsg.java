package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "LimitExceededFault",
   targetNamespace = "urn:vim25"
)
public class LimitExceededFaultMsg extends Exception {
   private LimitExceeded faultInfo;

   public LimitExceededFaultMsg(String var1, LimitExceeded var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public LimitExceededFaultMsg(String var1, LimitExceeded var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public LimitExceeded getFaultInfo() {
      return this.faultInfo;
   }
}
