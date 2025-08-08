package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "PatchBinariesNotFoundFault",
   targetNamespace = "urn:vim25"
)
public class PatchBinariesNotFoundFaultMsg extends Exception {
   private PatchBinariesNotFound faultInfo;

   public PatchBinariesNotFoundFaultMsg(String var1, PatchBinariesNotFound var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public PatchBinariesNotFoundFaultMsg(String var1, PatchBinariesNotFound var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public PatchBinariesNotFound getFaultInfo() {
      return this.faultInfo;
   }
}
