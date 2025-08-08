package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidLoginFault",
   targetNamespace = "urn:vim25"
)
public class InvalidLoginFaultMsg extends Exception {
   private InvalidLogin faultInfo;

   public InvalidLoginFaultMsg(String var1, InvalidLogin var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidLoginFaultMsg(String var1, InvalidLogin var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidLogin getFaultInfo() {
      return this.faultInfo;
   }
}
