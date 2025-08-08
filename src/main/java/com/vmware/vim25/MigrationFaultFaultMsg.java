package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "MigrationFaultFault",
   targetNamespace = "urn:vim25"
)
public class MigrationFaultFaultMsg extends Exception {
   private MigrationFault faultInfo;

   public MigrationFaultFaultMsg(String var1, MigrationFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public MigrationFaultFaultMsg(String var1, MigrationFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public MigrationFault getFaultInfo() {
      return this.faultInfo;
   }
}
