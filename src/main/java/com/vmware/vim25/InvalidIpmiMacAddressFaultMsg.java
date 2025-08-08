package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidIpmiMacAddressFault",
   targetNamespace = "urn:vim25"
)
public class InvalidIpmiMacAddressFaultMsg extends Exception {
   private InvalidIpmiMacAddress faultInfo;

   public InvalidIpmiMacAddressFaultMsg(String var1, InvalidIpmiMacAddress var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidIpmiMacAddressFaultMsg(String var1, InvalidIpmiMacAddress var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidIpmiMacAddress getFaultInfo() {
      return this.faultInfo;
   }
}
