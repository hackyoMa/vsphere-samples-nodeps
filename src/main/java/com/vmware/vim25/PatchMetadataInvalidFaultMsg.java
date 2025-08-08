package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "PatchMetadataInvalidFault",
   targetNamespace = "urn:vim25"
)
public class PatchMetadataInvalidFaultMsg extends Exception {
   private PatchMetadataInvalid faultInfo;

   public PatchMetadataInvalidFaultMsg(String var1, PatchMetadataInvalid var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public PatchMetadataInvalidFaultMsg(String var1, PatchMetadataInvalid var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public PatchMetadataInvalid getFaultInfo() {
      return this.faultInfo;
   }
}
