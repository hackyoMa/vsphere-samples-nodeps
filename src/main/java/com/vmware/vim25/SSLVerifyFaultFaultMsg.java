package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "SSLVerifyFaultFault",
   targetNamespace = "urn:vim25"
)
public class SSLVerifyFaultFaultMsg extends Exception {
   private SSLVerifyFault faultInfo;

   public SSLVerifyFaultFaultMsg(String var1, SSLVerifyFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public SSLVerifyFaultFaultMsg(String var1, SSLVerifyFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public SSLVerifyFault getFaultInfo() {
      return this.faultInfo;
   }
}
