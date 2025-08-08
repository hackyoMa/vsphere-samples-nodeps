package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "ConcurrentAccessFault",
   targetNamespace = "urn:vim25"
)
public class ConcurrentAccessFaultMsg extends Exception {
   private ConcurrentAccess faultInfo;

   public ConcurrentAccessFaultMsg(String var1, ConcurrentAccess var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public ConcurrentAccessFaultMsg(String var1, ConcurrentAccess var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public ConcurrentAccess getFaultInfo() {
      return this.faultInfo;
   }
}
