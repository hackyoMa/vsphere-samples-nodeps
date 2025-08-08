package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "FileAlreadyExistsFault",
   targetNamespace = "urn:vim25"
)
public class FileAlreadyExistsFaultMsg extends Exception {
   private FileAlreadyExists faultInfo;

   public FileAlreadyExistsFaultMsg(String var1, FileAlreadyExists var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public FileAlreadyExistsFaultMsg(String var1, FileAlreadyExists var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public FileAlreadyExists getFaultInfo() {
      return this.faultInfo;
   }
}
