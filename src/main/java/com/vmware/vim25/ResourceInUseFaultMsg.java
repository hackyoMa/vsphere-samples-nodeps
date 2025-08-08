package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "ResourceInUseFault",
   targetNamespace = "urn:vim25"
)
public class ResourceInUseFaultMsg extends Exception {
   private ResourceInUse faultInfo;

   public ResourceInUseFaultMsg(String var1, ResourceInUse var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public ResourceInUseFaultMsg(String var1, ResourceInUse var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public ResourceInUse getFaultInfo() {
      return this.faultInfo;
   }
}
