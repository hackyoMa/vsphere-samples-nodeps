package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineSriovNetworkDevicePoolInfo",
   propOrder = {"switchKey", "switchUuid"}
)
public class VirtualMachineSriovNetworkDevicePoolInfo extends VirtualMachineSriovDevicePoolInfo {
   protected String switchKey;
   protected String switchUuid;

   public String getSwitchKey() {
      return this.switchKey;
   }

   public void setSwitchKey(String var1) {
      this.switchKey = var1;
   }

   public String getSwitchUuid() {
      return this.switchUuid;
   }

   public void setSwitchUuid(String var1) {
      this.switchUuid = var1;
   }
}
