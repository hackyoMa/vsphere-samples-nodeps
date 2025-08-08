package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "DatacenterMismatchFault",
   targetNamespace = "urn:vim25"
)
public class DatacenterMismatchFaultMsg extends Exception {
   private DatacenterMismatch faultInfo;

   public DatacenterMismatchFaultMsg(String var1, DatacenterMismatch var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public DatacenterMismatchFaultMsg(String var1, DatacenterMismatch var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public DatacenterMismatch getFaultInfo() {
      return this.faultInfo;
   }
}
