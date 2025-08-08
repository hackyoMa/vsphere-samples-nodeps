package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "TimedoutFault",
   targetNamespace = "urn:vim25"
)
public class TimedoutFaultMsg extends Exception {
   private Timedout faultInfo;

   public TimedoutFaultMsg(String var1, Timedout var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public TimedoutFaultMsg(String var1, Timedout var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public Timedout getFaultInfo() {
      return this.faultInfo;
   }
}
