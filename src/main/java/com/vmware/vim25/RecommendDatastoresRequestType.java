package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RecommendDatastoresRequestType",
   propOrder = {"_this", "storageSpec"}
)
public class RecommendDatastoresRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected StoragePlacementSpec storageSpec;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public StoragePlacementSpec getStorageSpec() {
      return this.storageSpec;
   }

   public void setStorageSpec(StoragePlacementSpec var1) {
      this.storageSpec = var1;
   }
}
