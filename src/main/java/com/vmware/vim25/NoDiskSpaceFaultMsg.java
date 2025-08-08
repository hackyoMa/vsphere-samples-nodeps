package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "NoDiskSpaceFault",
   targetNamespace = "urn:vim25"
)
public class NoDiskSpaceFaultMsg extends Exception {
   private NoDiskSpace faultInfo;

   public NoDiskSpaceFaultMsg(String var1, NoDiskSpace var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public NoDiskSpaceFaultMsg(String var1, NoDiskSpace var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public NoDiskSpace getFaultInfo() {
      return this.faultInfo;
   }
}
