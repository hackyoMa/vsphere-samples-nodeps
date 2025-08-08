package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "HostConfigFaultFault",
   targetNamespace = "urn:vim25"
)
public class HostConfigFaultFaultMsg extends Exception {
   private HostConfigFault faultInfo;

   public HostConfigFaultFaultMsg(String var1, HostConfigFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public HostConfigFaultFaultMsg(String var1, HostConfigFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public HostConfigFault getFaultInfo() {
      return this.faultInfo;
   }
}
