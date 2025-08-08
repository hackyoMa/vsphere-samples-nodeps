package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "PatchNotApplicableFault",
   targetNamespace = "urn:vim25"
)
public class PatchNotApplicableFaultMsg extends Exception {
   private PatchNotApplicable faultInfo;

   public PatchNotApplicableFaultMsg(String var1, PatchNotApplicable var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public PatchNotApplicableFaultMsg(String var1, PatchNotApplicable var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public PatchNotApplicable getFaultInfo() {
      return this.faultInfo;
   }
}
