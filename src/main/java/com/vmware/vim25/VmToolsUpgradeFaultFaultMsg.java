package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "VmToolsUpgradeFaultFault",
   targetNamespace = "urn:vim25"
)
public class VmToolsUpgradeFaultFaultMsg extends Exception {
   private VmToolsUpgradeFault faultInfo;

   public VmToolsUpgradeFaultFaultMsg(String var1, VmToolsUpgradeFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public VmToolsUpgradeFaultFaultMsg(String var1, VmToolsUpgradeFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public VmToolsUpgradeFault getFaultInfo() {
      return this.faultInfo;
   }
}
