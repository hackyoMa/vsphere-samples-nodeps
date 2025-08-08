package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "UserNotFoundFault",
   targetNamespace = "urn:vim25"
)
public class UserNotFoundFaultMsg extends Exception {
   private UserNotFound faultInfo;

   public UserNotFoundFaultMsg(String var1, UserNotFound var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public UserNotFoundFaultMsg(String var1, UserNotFound var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public UserNotFound getFaultInfo() {
      return this.faultInfo;
   }
}
