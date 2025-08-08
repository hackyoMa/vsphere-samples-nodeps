package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidLicenseFault",
   targetNamespace = "urn:vim25"
)
public class InvalidLicenseFaultMsg extends Exception {
   private InvalidLicense faultInfo;

   public InvalidLicenseFaultMsg(String var1, InvalidLicense var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidLicenseFaultMsg(String var1, InvalidLicense var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidLicense getFaultInfo() {
      return this.faultInfo;
   }
}
