package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "FcoeFaultPnicHasNoPortSetFault",
   targetNamespace = "urn:vim25"
)
public class FcoeFaultPnicHasNoPortSetFaultMsg extends Exception {
   private FcoeFaultPnicHasNoPortSet faultInfo;

   public FcoeFaultPnicHasNoPortSetFaultMsg(String var1, FcoeFaultPnicHasNoPortSet var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public FcoeFaultPnicHasNoPortSetFaultMsg(String var1, FcoeFaultPnicHasNoPortSet var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public FcoeFaultPnicHasNoPortSet getFaultInfo() {
      return this.faultInfo;
   }
}
