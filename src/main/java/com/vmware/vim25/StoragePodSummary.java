package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StoragePodSummary",
   propOrder = {"name", "capacity", "freeSpace"}
)
public class StoragePodSummary extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   protected long capacity;
   protected long freeSpace;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public long getCapacity() {
      return this.capacity;
   }

   public void setCapacity(long var1) {
      this.capacity = var1;
   }

   public long getFreeSpace() {
      return this.freeSpace;
   }

   public void setFreeSpace(long var1) {
      this.freeSpace = var1;
   }
}
