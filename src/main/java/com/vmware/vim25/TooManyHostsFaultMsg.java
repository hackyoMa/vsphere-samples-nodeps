package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "TooManyHostsFault",
   targetNamespace = "urn:vim25"
)
public class TooManyHostsFaultMsg extends Exception {
   private TooManyHosts faultInfo;

   public TooManyHostsFaultMsg(String var1, TooManyHosts var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public TooManyHostsFaultMsg(String var1, TooManyHosts var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public TooManyHosts getFaultInfo() {
      return this.faultInfo;
   }
}
