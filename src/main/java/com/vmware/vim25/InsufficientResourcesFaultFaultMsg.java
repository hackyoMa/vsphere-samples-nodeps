package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InsufficientResourcesFaultFault",
   targetNamespace = "urn:vim25"
)
public class InsufficientResourcesFaultFaultMsg extends Exception {
   private InsufficientResourcesFault faultInfo;

   public InsufficientResourcesFaultFaultMsg(String var1, InsufficientResourcesFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InsufficientResourcesFaultFaultMsg(String var1, InsufficientResourcesFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InsufficientResourcesFault getFaultInfo() {
      return this.faultInfo;
   }
}
