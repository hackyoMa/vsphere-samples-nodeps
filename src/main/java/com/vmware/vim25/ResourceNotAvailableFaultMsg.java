package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "ResourceNotAvailableFault",
   targetNamespace = "urn:vim25"
)
public class ResourceNotAvailableFaultMsg extends Exception {
   private ResourceNotAvailable faultInfo;

   public ResourceNotAvailableFaultMsg(String var1, ResourceNotAvailable var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public ResourceNotAvailableFaultMsg(String var1, ResourceNotAvailable var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public ResourceNotAvailable getFaultInfo() {
      return this.faultInfo;
   }
}
