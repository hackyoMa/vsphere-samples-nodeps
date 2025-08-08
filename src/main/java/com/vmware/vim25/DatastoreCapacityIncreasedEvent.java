package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DatastoreCapacityIncreasedEvent",
   propOrder = {"oldCapacity", "newCapacity"}
)
public class DatastoreCapacityIncreasedEvent extends DatastoreEvent {
   protected long oldCapacity;
   protected long newCapacity;

   public long getOldCapacity() {
      return this.oldCapacity;
   }

   public void setOldCapacity(long var1) {
      this.oldCapacity = var1;
   }

   public long getNewCapacity() {
      return this.newCapacity;
   }

   public void setNewCapacity(long var1) {
      this.newCapacity = var1;
   }
}
