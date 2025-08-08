package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "DisallowedMigrationDeviceAttachedFault",
   targetNamespace = "urn:vim25"
)
public class DisallowedMigrationDeviceAttachedFaultMsg extends Exception {
   private DisallowedMigrationDeviceAttached faultInfo;

   public DisallowedMigrationDeviceAttachedFaultMsg(String var1, DisallowedMigrationDeviceAttached var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public DisallowedMigrationDeviceAttachedFaultMsg(String var1, DisallowedMigrationDeviceAttached var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public DisallowedMigrationDeviceAttached getFaultInfo() {
      return this.faultInfo;
   }
}
