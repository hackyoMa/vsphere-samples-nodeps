package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "PatchInstallFailedFault",
   targetNamespace = "urn:vim25"
)
public class PatchInstallFailedFaultMsg extends Exception {
   private PatchInstallFailed faultInfo;

   public PatchInstallFailedFaultMsg(String var1, PatchInstallFailed var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public PatchInstallFailedFaultMsg(String var1, PatchInstallFailed var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public PatchInstallFailed getFaultInfo() {
      return this.faultInfo;
   }
}
