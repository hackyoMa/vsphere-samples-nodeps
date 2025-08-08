package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "VmConfigFaultFault",
   targetNamespace = "urn:vim25"
)
public class VmConfigFaultFaultMsg extends Exception {
   private VmConfigFault faultInfo;

   public VmConfigFaultFaultMsg(String var1, VmConfigFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public VmConfigFaultFaultMsg(String var1, VmConfigFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public VmConfigFault getFaultInfo() {
      return this.faultInfo;
   }
}
