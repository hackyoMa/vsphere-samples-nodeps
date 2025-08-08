package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostInventoryFullEvent",
   propOrder = {"capacity"}
)
public class HostInventoryFullEvent extends LicenseEvent {
   protected int capacity;

   public int getCapacity() {
      return this.capacity;
   }

   public void setCapacity(int var1) {
      this.capacity = var1;
   }
}
