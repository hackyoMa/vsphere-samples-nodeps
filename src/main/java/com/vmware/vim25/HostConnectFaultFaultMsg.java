package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "HostConnectFaultFault",
   targetNamespace = "urn:vim25"
)
public class HostConnectFaultFaultMsg extends Exception {
   private HostConnectFault faultInfo;

   public HostConnectFaultFaultMsg(String var1, HostConnectFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public HostConnectFaultFaultMsg(String var1, HostConnectFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public HostConnectFault getFaultInfo() {
      return this.faultInfo;
   }
}
