package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "LicenseServerUnavailableFault",
   targetNamespace = "urn:vim25"
)
public class LicenseServerUnavailableFaultMsg extends Exception {
   private LicenseServerUnavailable faultInfo;

   public LicenseServerUnavailableFaultMsg(String var1, LicenseServerUnavailable var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public LicenseServerUnavailableFaultMsg(String var1, LicenseServerUnavailable var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public LicenseServerUnavailable getFaultInfo() {
      return this.faultInfo;
   }
}
