package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ExtendVirtualDiskRequestType",
   propOrder = {"_this", "name", "datacenter", "newCapacityKb", "eagerZero"}
)
public class ExtendVirtualDiskRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String name;
   protected ManagedObjectReference datacenter;
   protected long newCapacityKb;
   protected Boolean eagerZero;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public ManagedObjectReference getDatacenter() {
      return this.datacenter;
   }

   public void setDatacenter(ManagedObjectReference var1) {
      this.datacenter = var1;
   }

   public long getNewCapacityKb() {
      return this.newCapacityKb;
   }

   public void setNewCapacityKb(long var1) {
      this.newCapacityKb = var1;
   }

   public Boolean isEagerZero() {
      return this.eagerZero;
   }

   public void setEagerZero(Boolean var1) {
      this.eagerZero = var1;
   }
}
