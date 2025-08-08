package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "FileNotFoundFault",
   targetNamespace = "urn:vim25"
)
public class FileNotFoundFaultMsg extends Exception {
   private FileNotFound faultInfo;

   public FileNotFoundFaultMsg(String var1, FileNotFound var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public FileNotFoundFaultMsg(String var1, FileNotFound var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public FileNotFound getFaultInfo() {
      return this.faultInfo;
   }
}
