package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "NoSubjectNameFault",
   targetNamespace = "urn:vim25"
)
public class NoSubjectNameFaultMsg extends Exception {
   private NoSubjectName faultInfo;

   public NoSubjectNameFaultMsg(String var1, NoSubjectName var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public NoSubjectNameFaultMsg(String var1, NoSubjectName var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public NoSubjectName getFaultInfo() {
      return this.faultInfo;
   }
}
