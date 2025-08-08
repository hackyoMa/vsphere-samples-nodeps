package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "HttpFaultFault",
   targetNamespace = "urn:vim25"
)
public class HttpFaultFaultMsg extends Exception {
   private HttpFault faultInfo;

   public HttpFaultFaultMsg(String var1, HttpFault var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public HttpFaultFaultMsg(String var1, HttpFault var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public HttpFault getFaultInfo() {
      return this.faultInfo;
   }
}
