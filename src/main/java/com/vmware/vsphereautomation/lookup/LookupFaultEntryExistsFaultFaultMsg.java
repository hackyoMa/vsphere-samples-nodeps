package com.vmware.vsphereautomation.lookup;

import javax.xml.ws.WebFault;

@WebFault(
   name = "LookupFaultEntryExistsFaultFault",
   targetNamespace = "urn:lookup"
)
public class LookupFaultEntryExistsFaultFaultMsg extends Exception {
   private LookupFaultEntryExistsFault faultInfo;

   public LookupFaultEntryExistsFaultFaultMsg(String var1, LookupFaultEntryExistsFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public LookupFaultEntryExistsFaultFaultMsg(String var1, LookupFaultEntryExistsFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public LookupFaultEntryExistsFault getFaultInfo() {
      return this.faultInfo;
   }
}
