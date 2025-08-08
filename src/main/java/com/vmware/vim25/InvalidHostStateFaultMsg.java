package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidHostStateFault",
   targetNamespace = "urn:vim25"
)
public class InvalidHostStateFaultMsg extends Exception {
   private InvalidHostState faultInfo;

   public InvalidHostStateFaultMsg(String var1, InvalidHostState var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidHostStateFaultMsg(String var1, InvalidHostState var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidHostState getFaultInfo() {
      return this.faultInfo;
   }
}
