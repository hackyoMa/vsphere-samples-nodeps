package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "NotSupportedFault",
   targetNamespace = "urn:vim25"
)
public class NotSupportedFaultMsg extends Exception {
   private NotSupported faultInfo;

   public NotSupportedFaultMsg(String var1, NotSupported var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public NotSupportedFaultMsg(String var1, NotSupported var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public NotSupported getFaultInfo() {
      return this.faultInfo;
   }
}
