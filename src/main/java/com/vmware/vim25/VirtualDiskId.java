package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskId",
   propOrder = {"vm", "diskId"}
)
public class VirtualDiskId extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   protected int diskId;

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public int getDiskId() {
      return this.diskId;
   }

   public void setDiskId(int var1) {
      this.diskId = var1;
   }
}
