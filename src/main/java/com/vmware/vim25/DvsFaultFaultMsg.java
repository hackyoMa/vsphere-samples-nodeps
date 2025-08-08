package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "DvsFaultFault",
   targetNamespace = "urn:vim25"
)
public class DvsFaultFaultMsg extends Exception {
   private DvsFault faultInfo;

   public DvsFaultFaultMsg(String var1, DvsFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public DvsFaultFaultMsg(String var1, DvsFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public DvsFault getFaultInfo() {
      return this.faultInfo;
   }
}
