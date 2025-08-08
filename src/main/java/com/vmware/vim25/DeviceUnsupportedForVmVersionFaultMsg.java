package com.vmware.vim25;

import javax.xml.ws.WebFault;

@WebFault(
   name = "DeviceUnsupportedForVmVersionFault",
   targetNamespace = "urn:vim25"
)
public class DeviceUnsupportedForVmVersionFaultMsg extends Exception {
   private DeviceUnsupportedForVmVersion faultInfo;

   public DeviceUnsupportedForVmVersionFaultMsg(String var1, DeviceUnsupportedForVmVersion var2) {
      super(var1);
      this.faultInfo = var2;
   }

   public DeviceUnsupportedForVmVersionFaultMsg(String var1, DeviceUnsupportedForVmVersion var2, Throwable var3) {
      super(var1, var3);
      this.faultInfo = var2;
   }

   public DeviceUnsupportedForVmVersion getFaultInfo() {
      return this.faultInfo;
   }
}
