package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "RecordReplayDisabledFault",
   targetNamespace = "urn:vim25"
)
public class RecordReplayDisabledFaultMsg extends Exception {
   private RecordReplayDisabled faultInfo;

   public RecordReplayDisabledFaultMsg(String var1, RecordReplayDisabled var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public RecordReplayDisabledFaultMsg(String var1, RecordReplayDisabled var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public RecordReplayDisabled getFaultInfo() {
      return this.faultInfo;
   }
}
