package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "ProfileUpdateFailedFault",
   targetNamespace = "urn:vim25"
)
public class ProfileUpdateFailedFaultMsg extends Exception {
   private ProfileUpdateFailed faultInfo;

   public ProfileUpdateFailedFaultMsg(String var1, ProfileUpdateFailed var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public ProfileUpdateFailedFaultMsg(String var1, ProfileUpdateFailed var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public ProfileUpdateFailed getFaultInfo() {
      return this.faultInfo;
   }
}
