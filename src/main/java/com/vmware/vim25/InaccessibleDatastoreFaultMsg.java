package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InaccessibleDatastoreFault",
   targetNamespace = "urn:vim25"
)
public class InaccessibleDatastoreFaultMsg extends Exception {
   private InaccessibleDatastore faultInfo;

   public InaccessibleDatastoreFaultMsg(String var1, InaccessibleDatastore var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InaccessibleDatastoreFaultMsg(String var1, InaccessibleDatastore var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InaccessibleDatastore getFaultInfo() {
      return this.faultInfo;
   }
}
