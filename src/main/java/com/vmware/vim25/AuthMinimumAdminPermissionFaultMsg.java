package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "AuthMinimumAdminPermissionFault",
   targetNamespace = "urn:vim25"
)
public class AuthMinimumAdminPermissionFaultMsg extends Exception {
   private AuthMinimumAdminPermission faultInfo;

   public AuthMinimumAdminPermissionFaultMsg(String var1, AuthMinimumAdminPermission var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public AuthMinimumAdminPermissionFaultMsg(String var1, AuthMinimumAdminPermission var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public AuthMinimumAdminPermission getFaultInfo() {
      return this.faultInfo;
   }
}
