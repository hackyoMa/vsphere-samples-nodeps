package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "EVCConfigFaultFault",
   targetNamespace = "urn:vim25"
)
public class EVCConfigFaultFaultMsg extends Exception {
   private EVCConfigFault faultInfo;

   public EVCConfigFaultFaultMsg(String var1, EVCConfigFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public EVCConfigFaultFaultMsg(String var1, EVCConfigFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public EVCConfigFault getFaultInfo() {
      return this.faultInfo;
   }
}
