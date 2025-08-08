package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DatastoreHostMount",
   propOrder = {"key", "mountInfo"}
)
public class DatastoreHostMount extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference key;
   @XmlElement(
      required = true
   )
   protected HostMountInfo mountInfo;

   public ManagedObjectReference getKey() {
      return this.key;
   }

   public void setKey(ManagedObjectReference var1) {
      this.key = var1;
   }

   public HostMountInfo getMountInfo() {
      return this.mountInfo;
   }

   public void setMountInfo(HostMountInfo var1) {
      this.mountInfo = var1;
   }
}
