package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "NotFoundFault",
   targetNamespace = "urn:vim25"
)
public class NotFoundFaultMsg extends Exception {
   private NotFound faultInfo;

   public NotFoundFaultMsg(String var1, NotFound var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public NotFoundFaultMsg(String var1, NotFound var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public NotFound getFaultInfo() {
      return this.faultInfo;
   }
}
