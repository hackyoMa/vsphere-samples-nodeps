package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "FileFaultFault",
   targetNamespace = "urn:vim25"
)
public class FileFaultFaultMsg extends Exception {
   private FileFault faultInfo;

   public FileFaultFaultMsg(String var1, FileFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public FileFaultFaultMsg(String var1, FileFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public FileFault getFaultInfo() {
      return this.faultInfo;
   }
}
