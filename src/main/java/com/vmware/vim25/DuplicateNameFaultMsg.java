package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "DuplicateNameFault",
   targetNamespace = "urn:vim25"
)
public class DuplicateNameFaultMsg extends Exception {
   private DuplicateName faultInfo;

   public DuplicateNameFaultMsg(String var1, DuplicateName var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public DuplicateNameFaultMsg(String var1, DuplicateName var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public DuplicateName getFaultInfo() {
      return this.faultInfo;
   }
}
