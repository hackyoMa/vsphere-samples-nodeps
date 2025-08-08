package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "RollbackFailureFault",
   targetNamespace = "urn:vim25"
)
public class RollbackFailureFaultMsg extends Exception {
   private RollbackFailure faultInfo;

   public RollbackFailureFaultMsg(String var1, RollbackFailure var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public RollbackFailureFaultMsg(String var1, RollbackFailure var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public RollbackFailure getFaultInfo() {
      return this.faultInfo;
   }
}
