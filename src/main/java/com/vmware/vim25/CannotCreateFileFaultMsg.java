package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "CannotCreateFileFault",
   targetNamespace = "urn:vim25"
)
public class CannotCreateFileFaultMsg extends Exception {
   private CannotCreateFile faultInfo;

   public CannotCreateFileFaultMsg(String var1, CannotCreateFile var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public CannotCreateFileFaultMsg(String var1, CannotCreateFile var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public CannotCreateFile getFaultInfo() {
      return this.faultInfo;
   }
}
