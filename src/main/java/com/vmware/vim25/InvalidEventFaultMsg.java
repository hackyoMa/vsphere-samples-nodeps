package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidEventFault",
   targetNamespace = "urn:vim25"
)
public class InvalidEventFaultMsg extends Exception {
   private InvalidEvent faultInfo;

   public InvalidEventFaultMsg(String var1, InvalidEvent var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidEventFaultMsg(String var1, InvalidEvent var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidEvent getFaultInfo() {
      return this.faultInfo;
   }
}
