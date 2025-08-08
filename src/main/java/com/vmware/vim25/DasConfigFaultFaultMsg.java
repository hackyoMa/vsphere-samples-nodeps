package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "DasConfigFaultFault",
   targetNamespace = "urn:vim25"
)
public class DasConfigFaultFaultMsg extends Exception {
   private DasConfigFault faultInfo;

   public DasConfigFaultFaultMsg(String var1, DasConfigFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public DasConfigFaultFaultMsg(String var1, DasConfigFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public DasConfigFault getFaultInfo() {
      return this.faultInfo;
   }
}
