package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "SSPIChallengeFault",
   targetNamespace = "urn:vim25"
)
public class SSPIChallengeFaultMsg extends Exception {
   private SSPIChallenge faultInfo;

   public SSPIChallengeFaultMsg(String var1, SSPIChallenge var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public SSPIChallengeFaultMsg(String var1, SSPIChallenge var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public SSPIChallenge getFaultInfo() {
      return this.faultInfo;
   }
}
