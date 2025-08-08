package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "DvsNotAuthorizedFault",
   targetNamespace = "urn:vim25"
)
public class DvsNotAuthorizedFaultMsg extends Exception {
   private DvsNotAuthorized faultInfo;

   public DvsNotAuthorizedFaultMsg(String var1, DvsNotAuthorized var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public DvsNotAuthorizedFaultMsg(String var1, DvsNotAuthorized var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public DvsNotAuthorized getFaultInfo() {
      return this.faultInfo;
   }
}
