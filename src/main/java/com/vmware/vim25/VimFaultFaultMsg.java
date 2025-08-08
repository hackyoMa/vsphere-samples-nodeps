package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "VimFaultFault",
   targetNamespace = "urn:vim25"
)
public class VimFaultFaultMsg extends Exception {
   private VimFault faultInfo;

   public VimFaultFaultMsg(String var1, VimFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public VimFaultFaultMsg(String var1, VimFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public VimFault getFaultInfo() {
      return this.faultInfo;
   }
}
