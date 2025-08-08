package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "FilterInUseFault",
   targetNamespace = "urn:vim25"
)
public class FilterInUseFaultMsg extends Exception {
   private FilterInUse faultInfo;

   public FilterInUseFaultMsg(String var1, FilterInUse var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public FilterInUseFaultMsg(String var1, FilterInUse var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public FilterInUse getFaultInfo() {
      return this.faultInfo;
   }
}
