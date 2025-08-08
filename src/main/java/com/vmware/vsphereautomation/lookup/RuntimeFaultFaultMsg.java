package com.vmware.vsphereautomation.lookup;

import javax.xml.ws.WebFault;

@WebFault(
   name = "RuntimeFaultFault",
   targetNamespace = "urn:lookup"
)
public class RuntimeFaultFaultMsg extends Exception {
   private RuntimeFault faultInfo;

   public RuntimeFaultFaultMsg(String var1, RuntimeFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public RuntimeFaultFaultMsg(String var1, RuntimeFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public RuntimeFault getFaultInfo() {
      return this.faultInfo;
   }
}
