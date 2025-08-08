package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "DatastoreNotWritableOnHostFault",
   targetNamespace = "urn:vim25"
)
public class DatastoreNotWritableOnHostFaultMsg extends Exception {
   private DatastoreNotWritableOnHost faultInfo;

   public DatastoreNotWritableOnHostFaultMsg(String var1, DatastoreNotWritableOnHost var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public DatastoreNotWritableOnHostFaultMsg(String var1, DatastoreNotWritableOnHost var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public DatastoreNotWritableOnHost getFaultInfo() {
      return this.faultInfo;
   }
}
