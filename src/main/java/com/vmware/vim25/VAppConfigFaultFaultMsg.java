package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "VAppConfigFaultFault",
   targetNamespace = "urn:vim25"
)
public class VAppConfigFaultFaultMsg extends Exception {
   private VAppConfigFault faultInfo;

   public VAppConfigFaultFaultMsg(String var1, VAppConfigFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public VAppConfigFaultFaultMsg(String var1, VAppConfigFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public VAppConfigFault getFaultInfo() {
      return this.faultInfo;
   }
}
