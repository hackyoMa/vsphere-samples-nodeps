package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "LicenseEntityNotFoundFault",
   targetNamespace = "urn:vim25"
)
public class LicenseEntityNotFoundFaultMsg extends Exception {
   private LicenseEntityNotFound faultInfo;

   public LicenseEntityNotFoundFaultMsg(String var1, LicenseEntityNotFound var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public LicenseEntityNotFoundFaultMsg(String var1, LicenseEntityNotFound var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public LicenseEntityNotFound getFaultInfo() {
      return this.faultInfo;
   }
}
