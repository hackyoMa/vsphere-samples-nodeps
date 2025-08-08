package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidDiskFormatFault",
   targetNamespace = "urn:vim25"
)
public class InvalidDiskFormatFaultMsg extends Exception {
   private InvalidDiskFormat faultInfo;

   public InvalidDiskFormatFaultMsg(String var1, InvalidDiskFormat var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidDiskFormatFaultMsg(String var1, InvalidDiskFormat var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidDiskFormat getFaultInfo() {
      return this.faultInfo;
   }
}
