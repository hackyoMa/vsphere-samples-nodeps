package com.vmware.vsphereautomation.lookup;

import javax.xml.ws.WebFault;

@WebFault(
   name = "LookupFaultEntryNotFoundFaultFault",
   targetNamespace = "urn:lookup"
)
public class LookupFaultEntryNotFoundFaultFaultMsg extends Exception {
   private LookupFaultEntryNotFoundFault faultInfo;

   public LookupFaultEntryNotFoundFaultFaultMsg(String var1, LookupFaultEntryNotFoundFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public LookupFaultEntryNotFoundFaultFaultMsg(String var1, LookupFaultEntryNotFoundFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public LookupFaultEntryNotFoundFault getFaultInfo() {
      return this.faultInfo;
   }
}
