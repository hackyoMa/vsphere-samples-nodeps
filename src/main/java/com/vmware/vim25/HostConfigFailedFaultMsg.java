package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "HostConfigFailedFault",
   targetNamespace = "urn:vim25"
)
public class HostConfigFailedFaultMsg extends Exception {
   private HostConfigFailed faultInfo;

   public HostConfigFailedFaultMsg(String var1, HostConfigFailed var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public HostConfigFailedFaultMsg(String var1, HostConfigFailed var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public HostConfigFailed getFaultInfo() {
      return this.faultInfo;
   }
}
