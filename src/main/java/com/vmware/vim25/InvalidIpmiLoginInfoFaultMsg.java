package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidIpmiLoginInfoFault",
   targetNamespace = "urn:vim25"
)
public class InvalidIpmiLoginInfoFaultMsg extends Exception {
   private InvalidIpmiLoginInfo faultInfo;

   public InvalidIpmiLoginInfoFaultMsg(String var1, InvalidIpmiLoginInfo var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidIpmiLoginInfoFaultMsg(String var1, InvalidIpmiLoginInfo var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidIpmiLoginInfo getFaultInfo() {
      return this.faultInfo;
   }
}
