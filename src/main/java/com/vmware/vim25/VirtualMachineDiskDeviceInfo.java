package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineDiskDeviceInfo",
   propOrder = {"capacity", "vm"}
)
@XmlSeeAlso({VirtualMachineScsiDiskDeviceInfo.class, VirtualMachineIdeDiskDeviceInfo.class})
public class VirtualMachineDiskDeviceInfo extends VirtualMachineTargetInfo {
   protected Long capacity;
   protected List<ManagedObjectReference> vm;

   public Long getCapacity() {
      return this.capacity;
   }

   public void setCapacity(Long var1) {
      this.capacity = var1;
   }

   public List<ManagedObjectReference> getVm() {
      if (this.vm == null) {
         this.vm = new ArrayList();
      }

      return this.vm;
   }
}
