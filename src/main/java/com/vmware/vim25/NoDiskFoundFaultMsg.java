package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "NoDiskFoundFault",
   targetNamespace = "urn:vim25"
)
public class NoDiskFoundFaultMsg extends Exception {
   private NoDiskFound faultInfo;

   public NoDiskFoundFaultMsg(String var1, NoDiskFound var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public NoDiskFoundFaultMsg(String var1, NoDiskFound var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public NoDiskFound getFaultInfo() {
      return this.faultInfo;
   }
}
