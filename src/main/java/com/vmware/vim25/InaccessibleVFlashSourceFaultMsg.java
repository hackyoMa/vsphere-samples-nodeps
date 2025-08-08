package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InaccessibleVFlashSourceFault",
   targetNamespace = "urn:vim25"
)
public class InaccessibleVFlashSourceFaultMsg extends Exception {
   private InaccessibleVFlashSource faultInfo;

   public InaccessibleVFlashSourceFaultMsg(String var1, InaccessibleVFlashSource var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InaccessibleVFlashSourceFaultMsg(String var1, InaccessibleVFlashSource var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InaccessibleVFlashSource getFaultInfo() {
      return this.faultInfo;
   }
}
