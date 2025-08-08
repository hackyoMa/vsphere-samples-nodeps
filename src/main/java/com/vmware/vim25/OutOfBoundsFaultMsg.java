package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "OutOfBoundsFault",
   targetNamespace = "urn:vim25"
)
public class OutOfBoundsFaultMsg extends Exception {
   private OutOfBounds faultInfo;

   public OutOfBoundsFaultMsg(String var1, OutOfBounds var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public OutOfBoundsFaultMsg(String var1, OutOfBounds var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public OutOfBounds getFaultInfo() {
      return this.faultInfo;
   }
}
