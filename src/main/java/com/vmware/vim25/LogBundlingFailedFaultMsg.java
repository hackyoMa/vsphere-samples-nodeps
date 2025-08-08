package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "LogBundlingFailedFault",
   targetNamespace = "urn:vim25"
)
public class LogBundlingFailedFaultMsg extends Exception {
   private LogBundlingFailed faultInfo;

   public LogBundlingFailedFaultMsg(String var1, LogBundlingFailed var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public LogBundlingFailedFaultMsg(String var1, LogBundlingFailed var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public LogBundlingFailed getFaultInfo() {
      return this.faultInfo;
   }
}
