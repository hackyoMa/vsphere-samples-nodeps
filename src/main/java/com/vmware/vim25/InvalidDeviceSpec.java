package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InvalidDeviceSpec",
   propOrder = {"deviceIndex"}
)
@XmlSeeAlso({InvalidController.class, DisallowedDiskModeChange.class, DeviceUnsupportedForVmVersion.class, DeviceHotPlugNotSupported.class, InvalidDeviceBacking.class, DeviceNotFound.class, MissingController.class, DeviceUnsupportedForVmPlatform.class, InvalidDeviceOperation.class})
public class InvalidDeviceSpec extends InvalidVmConfig {
   protected int deviceIndex;

   public int getDeviceIndex() {
      return this.deviceIndex;
   }

   public void setDeviceIndex(int var1) {
      this.deviceIndex = var1;
   }
}
