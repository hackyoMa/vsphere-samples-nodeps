package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SelectActivePartitionRequestType",
   propOrder = {"_this", "partition"}
)
public class SelectActivePartitionRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected HostScsiDiskPartition partition;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public HostScsiDiskPartition getPartition() {
      return this.partition;
   }

   public void setPartition(HostScsiDiskPartition var1) {
      this.partition = var1;
   }
}
