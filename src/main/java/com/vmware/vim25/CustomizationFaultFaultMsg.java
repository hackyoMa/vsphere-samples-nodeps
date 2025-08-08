package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "CustomizationFaultFault",
   targetNamespace = "urn:vim25"
)
public class CustomizationFaultFaultMsg extends Exception {
   private CustomizationFault faultInfo;

   public CustomizationFaultFaultMsg(String var1, CustomizationFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public CustomizationFaultFaultMsg(String var1, CustomizationFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public CustomizationFault getFaultInfo() {
      return this.faultInfo;
   }
}
