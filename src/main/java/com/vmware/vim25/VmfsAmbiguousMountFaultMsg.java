package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "VmfsAmbiguousMountFault",
   targetNamespace = "urn:vim25"
)
public class VmfsAmbiguousMountFaultMsg extends Exception {
   private VmfsAmbiguousMount faultInfo;

   public VmfsAmbiguousMountFaultMsg(String var1, VmfsAmbiguousMount var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public VmfsAmbiguousMountFaultMsg(String var1, VmfsAmbiguousMount var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public VmfsAmbiguousMount getFaultInfo() {
      return this.faultInfo;
   }
}
