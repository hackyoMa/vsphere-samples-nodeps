package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "BackupBlobWriteFailureFault",
   targetNamespace = "urn:vim25"
)
public class BackupBlobWriteFailureFaultMsg extends Exception {
   private BackupBlobWriteFailure faultInfo;

   public BackupBlobWriteFailureFaultMsg(String var1, BackupBlobWriteFailure var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public BackupBlobWriteFailureFaultMsg(String var1, BackupBlobWriteFailure var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public BackupBlobWriteFailure getFaultInfo() {
      return this.faultInfo;
   }
}
