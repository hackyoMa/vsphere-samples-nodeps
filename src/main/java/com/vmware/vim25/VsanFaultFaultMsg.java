package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "VsanFaultFault",
   targetNamespace = "urn:vim25"
)
public class VsanFaultFaultMsg extends Exception {
   private VsanFault faultInfo;

   public VsanFaultFaultMsg(String var1, VsanFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public VsanFaultFaultMsg(String var1, VsanFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public VsanFault getFaultInfo() {
      return this.faultInfo;
   }
}
