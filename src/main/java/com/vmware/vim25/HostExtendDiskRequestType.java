package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostExtendDiskRequestType",
   propOrder = {"_this", "id", "datastore", "newCapacityInMB"}
)
public class HostExtendDiskRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ID id;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference datastore;
   protected long newCapacityInMB;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ID getId() {
      return this.id;
   }

   public void setId(ID var1) {
      this.id = var1;
   }

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

   public long getNewCapacityInMB() {
      return this.newCapacityInMB;
   }

   public void setNewCapacityInMB(long var1) {
      this.newCapacityInMB = var1;
   }
}
