package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "RequestCanceledFault",
   targetNamespace = "urn:vim25"
)
public class RequestCanceledFaultMsg extends Exception {
   private RequestCanceled faultInfo;

   public RequestCanceledFaultMsg(String var1, RequestCanceled var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public RequestCanceledFaultMsg(String var1, RequestCanceled var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public RequestCanceled getFaultInfo() {
      return this.faultInfo;
   }
}
