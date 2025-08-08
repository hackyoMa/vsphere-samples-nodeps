package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineBootOptionsBootableEthernetDevice",
   propOrder = {"deviceKey"}
)
public class VirtualMachineBootOptionsBootableEthernetDevice extends VirtualMachineBootOptionsBootableDevice {
   protected int deviceKey;

   public int getDeviceKey() {
      return this.deviceKey;
   }

   public void setDeviceKey(int var1) {
      this.deviceKey = var1;
   }
}
