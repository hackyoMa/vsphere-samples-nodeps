package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AttachDiskRequestType",
   propOrder = {"_this", "diskId", "datastore", "controllerKey", "unitNumber"}
)
public class AttachDiskRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected ID diskId;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference datastore;
   protected Integer controllerKey;
   protected Integer unitNumber;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public ID getDiskId() {
      return this.diskId;
   }

   public void setDiskId(ID var1) {
      this.diskId = var1;
   }

   public ManagedObjectReference getDatastore() {
      return this.datastore;
   }

   public void setDatastore(ManagedObjectReference var1) {
      this.datastore = var1;
   }

   public Integer getControllerKey() {
      return this.controllerKey;
   }

   public void setControllerKey(Integer var1) {
      this.controllerKey = var1;
   }

   public Integer getUnitNumber() {
      return this.unitNumber;
   }

   public void setUnitNumber(Integer var1) {
      this.unitNumber = var1;
   }
}
