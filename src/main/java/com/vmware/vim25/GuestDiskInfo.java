package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestDiskInfo",
   propOrder = {"diskPath", "capacity", "freeSpace"}
)
public class GuestDiskInfo extends DynamicData {
   protected String diskPath;
   protected Long capacity;
   protected Long freeSpace;

   public String getDiskPath() {
      return this.diskPath;
   }

   public void setDiskPath(String var1) {
      this.diskPath = var1;
   }

   public Long getCapacity() {
      return this.capacity;
   }

   public void setCapacity(Long var1) {
      this.capacity = var1;
   }

   public Long getFreeSpace() {
      return this.freeSpace;
   }

   public void setFreeSpace(Long var1) {
      this.freeSpace = var1;
   }
}
