package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDeviceDeviceBackingInfo",
   propOrder = {"deviceName", "useAutoDetect"}
)
@XmlSeeAlso({VirtualSerialPortDeviceBackingInfo.class, VirtualEthernetCardLegacyNetworkBackingInfo.class, VirtualUSBRemoteHostBackingInfo.class, VirtualCdromPassthroughBackingInfo.class, VirtualPCIPassthroughDeviceBackingInfo.class, VirtualPointingDeviceDeviceBackingInfo.class, VirtualFloppyDeviceBackingInfo.class, VirtualSCSIPassthroughDeviceBackingInfo.class, VirtualUSBUSBBackingInfo.class, VirtualSoundCardDeviceBackingInfo.class, VirtualEthernetCardNetworkBackingInfo.class, VirtualDiskRawDiskVer2BackingInfo.class, VirtualCdromAtapiBackingInfo.class, VirtualParallelPortDeviceBackingInfo.class})
public class VirtualDeviceDeviceBackingInfo extends VirtualDeviceBackingInfo {
   @XmlElement(
      required = true
   )
   protected String deviceName;
   protected Boolean useAutoDetect;

   public String getDeviceName() {
      return this.deviceName;
   }

   public void setDeviceName(String var1) {
      this.deviceName = var1;
   }

   public Boolean isUseAutoDetect() {
      return this.useAutoDetect;
   }

   public void setUseAutoDetect(Boolean var1) {
      this.useAutoDetect = var1;
   }
}
