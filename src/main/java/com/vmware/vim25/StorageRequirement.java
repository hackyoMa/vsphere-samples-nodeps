package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageRequirement",
   propOrder = {"datastore", "freeSpaceRequiredInKb"}
)
public class StorageRequirement extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference datastore;
   protected long freeSpaceRequiredInKb;

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

   public long getFreeSpaceRequiredInKb() {
      return this.freeSpaceRequiredInKb;
   }

   public void setFreeSpaceRequiredInKb(long var1) {
      this.freeSpaceRequiredInKb = var1;
   }
}
