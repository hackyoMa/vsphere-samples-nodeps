package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "VmFaultToleranceIssueFault",
   targetNamespace = "urn:vim25"
)
public class VmFaultToleranceIssueFaultMsg extends Exception {
   private VmFaultToleranceIssue faultInfo;

   public VmFaultToleranceIssueFaultMsg(String var1, VmFaultToleranceIssue var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public VmFaultToleranceIssueFaultMsg(String var1, VmFaultToleranceIssue var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public VmFaultToleranceIssue getFaultInfo() {
      return this.faultInfo;
   }
}
