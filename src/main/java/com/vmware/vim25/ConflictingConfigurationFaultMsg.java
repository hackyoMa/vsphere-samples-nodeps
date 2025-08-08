package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "ConflictingConfigurationFault",
   targetNamespace = "urn:vim25"
)
public class ConflictingConfigurationFaultMsg extends Exception {
   private ConflictingConfiguration faultInfo;

   public ConflictingConfigurationFaultMsg(String var1, ConflictingConfiguration var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public ConflictingConfigurationFaultMsg(String var1, ConflictingConfiguration var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public ConflictingConfiguration getFaultInfo() {
      return this.faultInfo;
   }
}
