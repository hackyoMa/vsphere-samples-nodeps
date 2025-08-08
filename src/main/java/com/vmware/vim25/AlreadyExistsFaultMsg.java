package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "AlreadyExistsFault",
   targetNamespace = "urn:vim25"
)
public class AlreadyExistsFaultMsg extends Exception {
   private AlreadyExists faultInfo;

   public AlreadyExistsFaultMsg(String var1, AlreadyExists var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public AlreadyExistsFaultMsg(String var1, AlreadyExists var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public AlreadyExists getFaultInfo() {
      return this.faultInfo;
   }
}
