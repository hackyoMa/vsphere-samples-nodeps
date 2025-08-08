package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "GuestOperationsFaultFault",
   targetNamespace = "urn:vim25"
)
public class GuestOperationsFaultFaultMsg extends Exception {
   private GuestOperationsFault faultInfo;

   public GuestOperationsFaultFaultMsg(String var1, GuestOperationsFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public GuestOperationsFaultFaultMsg(String var1, GuestOperationsFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public GuestOperationsFault getFaultInfo() {
      return this.faultInfo;
   }
}
