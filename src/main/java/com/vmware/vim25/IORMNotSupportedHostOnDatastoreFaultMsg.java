package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "IORMNotSupportedHostOnDatastoreFault",
   targetNamespace = "urn:vim25"
)
public class IORMNotSupportedHostOnDatastoreFaultMsg extends Exception {
   private IORMNotSupportedHostOnDatastore faultInfo;

   public IORMNotSupportedHostOnDatastoreFaultMsg(String var1, IORMNotSupportedHostOnDatastore var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public IORMNotSupportedHostOnDatastoreFaultMsg(String var1, IORMNotSupportedHostOnDatastore var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public IORMNotSupportedHostOnDatastore getFaultInfo() {
      return this.faultInfo;
   }
}
