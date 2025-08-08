package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "RebootRequiredFault",
   targetNamespace = "urn:vim25"
)
public class RebootRequiredFaultMsg extends Exception {
   private RebootRequired faultInfo;

   public RebootRequiredFaultMsg(String var1, RebootRequired var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public RebootRequiredFaultMsg(String var1, RebootRequired var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public RebootRequired getFaultInfo() {
      return this.faultInfo;
   }
}
