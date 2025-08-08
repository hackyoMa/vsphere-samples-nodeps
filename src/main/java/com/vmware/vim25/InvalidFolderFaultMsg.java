package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidFolderFault",
   targetNamespace = "urn:vim25"
)
public class InvalidFolderFaultMsg extends Exception {
   private InvalidFolder faultInfo;

   public InvalidFolderFaultMsg(String var1, InvalidFolder var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidFolderFaultMsg(String var1, InvalidFolder var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidFolder getFaultInfo() {
      return this.faultInfo;
   }
}
