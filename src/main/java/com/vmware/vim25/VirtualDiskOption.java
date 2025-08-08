package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskOption",
   propOrder = {"capacityInKB", "ioAllocationOption", "vFlashCacheConfigOption"}
)
public class VirtualDiskOption extends VirtualDeviceOption {
   @XmlElement(
      required = true
   )
   protected LongOption capacityInKB;
   protected StorageIOAllocationOption ioAllocationOption;
   protected VirtualDiskOptionVFlashCacheConfigOption vFlashCacheConfigOption;

   public LongOption getCapacityInKB() {
      return this.capacityInKB;
   }

   public void setCapacityInKB(LongOption var1) {
      this.capacityInKB = var1;
   }

   public StorageIOAllocationOption getIoAllocationOption() {
      return this.ioAllocationOption;
   }

   public void setIoAllocationOption(StorageIOAllocationOption var1) {
      this.ioAllocationOption = var1;
   }

   public VirtualDiskOptionVFlashCacheConfigOption getVFlashCacheConfigOption() {
      return this.vFlashCacheConfigOption;
   }

   public void setVFlashCacheConfigOption(VirtualDiskOptionVFlashCacheConfigOption var1) {
      this.vFlashCacheConfigOption = var1;
   }
}
