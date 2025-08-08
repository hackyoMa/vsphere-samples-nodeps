package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "CannotAccessLocalSourceFault",
   targetNamespace = "urn:vim25"
)
public class CannotAccessLocalSourceFaultMsg extends Exception {
   private CannotAccessLocalSource faultInfo;

   public CannotAccessLocalSourceFaultMsg(String var1, CannotAccessLocalSource var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public CannotAccessLocalSourceFaultMsg(String var1, CannotAccessLocalSource var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public CannotAccessLocalSource getFaultInfo() {
      return this.faultInfo;
   }
}
