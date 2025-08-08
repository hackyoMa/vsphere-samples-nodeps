package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "IscsiFaultInvalidVnicFault",
   targetNamespace = "urn:vim25"
)
public class IscsiFaultInvalidVnicFaultMsg extends Exception {
   private IscsiFaultInvalidVnic faultInfo;

   public IscsiFaultInvalidVnicFaultMsg(String var1, IscsiFaultInvalidVnic var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public IscsiFaultInvalidVnicFaultMsg(String var1, IscsiFaultInvalidVnic var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public IscsiFaultInvalidVnic getFaultInfo() {
      return this.faultInfo;
   }
}
