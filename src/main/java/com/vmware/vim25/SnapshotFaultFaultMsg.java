package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "SnapshotFaultFault",
   targetNamespace = "urn:vim25"
)
public class SnapshotFaultFaultMsg extends Exception {
   private SnapshotFault faultInfo;

   public SnapshotFaultFaultMsg(String var1, SnapshotFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public SnapshotFaultFaultMsg(String var1, SnapshotFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public SnapshotFault getFaultInfo() {
      return this.faultInfo;
   }
}
