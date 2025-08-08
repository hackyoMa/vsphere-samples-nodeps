package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "AnswerFileUpdateFailedFault",
   targetNamespace = "urn:vim25"
)
public class AnswerFileUpdateFailedFaultMsg extends Exception {
   private AnswerFileUpdateFailed faultInfo;

   public AnswerFileUpdateFailedFaultMsg(String var1, AnswerFileUpdateFailed var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public AnswerFileUpdateFailedFaultMsg(String var1, AnswerFileUpdateFailed var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public AnswerFileUpdateFailed getFaultInfo() {
      return this.faultInfo;
   }
}
