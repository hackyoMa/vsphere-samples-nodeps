package com.vmware.vsphereautomation.lookup;

import javax.xml.ws.WebFault;

@WebFault(
   name = "SecurityErrorFault",
   targetNamespace = "urn:lookup"
)
public class SecurityErrorFaultMsg extends Exception {
   private SecurityError faultInfo;

   public SecurityErrorFaultMsg(String var1, SecurityError var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public SecurityErrorFaultMsg(String var1, SecurityError var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public SecurityError getFaultInfo() {
      return this.faultInfo;
   }
}
