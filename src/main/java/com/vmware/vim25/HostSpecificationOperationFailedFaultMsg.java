package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "HostSpecificationOperationFailedFault",
   targetNamespace = "urn:vim25"
)
public class HostSpecificationOperationFailedFaultMsg extends Exception {
   private HostSpecificationOperationFailed faultInfo;

   public HostSpecificationOperationFailedFaultMsg(String var1, HostSpecificationOperationFailed var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public HostSpecificationOperationFailedFaultMsg(String var1, HostSpecificationOperationFailed var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public HostSpecificationOperationFailed getFaultInfo() {
      return this.faultInfo;
   }
}
