package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "MissingControllerFault",
   targetNamespace = "urn:vim25"
)
public class MissingControllerFaultMsg extends Exception {
   private MissingController faultInfo;

   public MissingControllerFaultMsg(String var1, MissingController var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public MissingControllerFaultMsg(String var1, MissingController var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public MissingController getFaultInfo() {
      return this.faultInfo;
   }
}
