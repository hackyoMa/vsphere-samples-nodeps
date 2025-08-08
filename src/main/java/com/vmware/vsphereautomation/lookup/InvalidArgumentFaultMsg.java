package com.vmware.vsphereautomation.lookup;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidArgumentFault",
   targetNamespace = "urn:lookup"
)
public class InvalidArgumentFaultMsg extends Exception {
   private InvalidArgument faultInfo;

   public InvalidArgumentFaultMsg(String var1, InvalidArgument var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidArgumentFaultMsg(String var1, InvalidArgument var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidArgument getFaultInfo() {
      return this.faultInfo;
   }
}
