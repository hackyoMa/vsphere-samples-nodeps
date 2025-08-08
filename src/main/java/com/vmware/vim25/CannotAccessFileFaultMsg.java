package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "CannotAccessFileFault",
   targetNamespace = "urn:vim25"
)
public class CannotAccessFileFaultMsg extends Exception {
   private CannotAccessFile faultInfo;

   public CannotAccessFileFaultMsg(String var1, CannotAccessFile var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public CannotAccessFileFaultMsg(String var1, CannotAccessFile var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public CannotAccessFile getFaultInfo() {
      return this.faultInfo;
   }
}
