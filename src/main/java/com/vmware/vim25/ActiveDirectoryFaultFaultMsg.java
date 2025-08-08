package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "ActiveDirectoryFaultFault",
   targetNamespace = "urn:vim25"
)
public class ActiveDirectoryFaultFaultMsg extends Exception {
   private ActiveDirectoryFault faultInfo;

   public ActiveDirectoryFaultFaultMsg(String var1, ActiveDirectoryFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public ActiveDirectoryFaultFaultMsg(String var1, ActiveDirectoryFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public ActiveDirectoryFault getFaultInfo() {
      return this.faultInfo;
   }
}
