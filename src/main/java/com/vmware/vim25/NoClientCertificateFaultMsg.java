package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "NoClientCertificateFault",
   targetNamespace = "urn:vim25"
)
public class NoClientCertificateFaultMsg extends Exception {
   private NoClientCertificate faultInfo;

   public NoClientCertificateFaultMsg(String var1, NoClientCertificate var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public NoClientCertificateFaultMsg(String var1, NoClientCertificate var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public NoClientCertificate getFaultInfo() {
      return this.faultInfo;
   }
}
