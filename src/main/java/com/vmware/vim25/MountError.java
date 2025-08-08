package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MountError",
   propOrder = {"vm", "diskIndex"}
)
public class MountError extends CustomizationFault {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   protected int diskIndex;

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public int getDiskIndex() {
      return this.diskIndex;
   }

   public void setDiskIndex(int var1) {
      this.diskIndex = var1;
   }
}
