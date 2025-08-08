package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "HostIncompatibleForRecordReplayFault",
   targetNamespace = "urn:vim25"
)
public class HostIncompatibleForRecordReplayFaultMsg extends Exception {
   private HostIncompatibleForRecordReplay faultInfo;

   public HostIncompatibleForRecordReplayFaultMsg(String var1, HostIncompatibleForRecordReplay var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public HostIncompatibleForRecordReplayFaultMsg(String var1, HostIncompatibleForRecordReplay var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public HostIncompatibleForRecordReplay getFaultInfo() {
      return this.faultInfo;
   }
}
