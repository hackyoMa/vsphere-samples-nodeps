package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "InvalidDatastorePathFault",
   targetNamespace = "urn:vim25"
)
public class InvalidDatastorePathFaultMsg extends Exception {
   private InvalidDatastorePath faultInfo;

   public InvalidDatastorePathFaultMsg(String var1, InvalidDatastorePath var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public InvalidDatastorePathFaultMsg(String var1, InvalidDatastorePath var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public InvalidDatastorePath getFaultInfo() {
      return this.faultInfo;
   }
}
