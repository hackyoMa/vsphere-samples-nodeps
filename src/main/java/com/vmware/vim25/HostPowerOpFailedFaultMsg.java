package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "HostPowerOpFailedFault",
   targetNamespace = "urn:vim25"
)
public class HostPowerOpFailedFaultMsg extends Exception {
   private HostPowerOpFailed faultInfo;

   public HostPowerOpFailedFaultMsg(String var1, HostPowerOpFailed var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public HostPowerOpFailedFaultMsg(String var1, HostPowerOpFailed var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public HostPowerOpFailed getFaultInfo() {
      return this.faultInfo;
   }
}
