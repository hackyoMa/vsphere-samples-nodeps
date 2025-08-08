package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "PlatformConfigFaultFault",
   targetNamespace = "urn:vim25"
)
public class PlatformConfigFaultFaultMsg extends Exception {
   private PlatformConfigFault faultInfo;

   public PlatformConfigFaultFaultMsg(String var1, PlatformConfigFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public PlatformConfigFaultFaultMsg(String var1, PlatformConfigFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public PlatformConfigFault getFaultInfo() {
      return this.faultInfo;
   }
}
