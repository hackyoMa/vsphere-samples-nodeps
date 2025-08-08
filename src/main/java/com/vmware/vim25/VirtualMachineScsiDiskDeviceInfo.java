package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineScsiDiskDeviceInfo",
   propOrder = {"disk", "transportHint", "lunNumber"}
)
public class VirtualMachineScsiDiskDeviceInfo extends VirtualMachineDiskDeviceInfo {
   protected HostScsiDisk disk;
   protected String transportHint;
   protected Integer lunNumber;

   public HostScsiDisk getDisk() {
      return this.disk;
   }

   public void setDisk(HostScsiDisk var1) {
      this.disk = var1;
   }

   public String getTransportHint() {
      return this.transportHint;
   }

   public void setTransportHint(String var1) {
      this.transportHint = var1;
   }

   public Integer getLunNumber() {
      return this.lunNumber;
   }

   public void setLunNumber(Integer var1) {
      this.lunNumber = var1;
   }
}
