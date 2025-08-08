package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "ToolsUnavailableFault",
   targetNamespace = "urn:vim25"
)
public class ToolsUnavailableFaultMsg extends Exception {
   private ToolsUnavailable faultInfo;

   public ToolsUnavailableFaultMsg(String var1, ToolsUnavailable var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public ToolsUnavailableFaultMsg(String var1, ToolsUnavailable var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public ToolsUnavailable getFaultInfo() {
      return this.faultInfo;
   }
}
