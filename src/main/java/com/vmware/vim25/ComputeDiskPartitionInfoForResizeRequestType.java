package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ComputeDiskPartitionInfoForResizeRequestType",
   propOrder = {"_this", "partition", "blockRange", "partitionFormat"}
)
public class ComputeDiskPartitionInfoForResizeRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected HostScsiDiskPartition partition;
   @XmlElement(
      required = true
   )
   protected HostDiskPartitionBlockRange blockRange;
   protected String partitionFormat;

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

   public HostDiskPartitionBlockRange getBlockRange() {
      return this.blockRange;
   }

   public void setBlockRange(HostDiskPartitionBlockRange var1) {
      this.blockRange = var1;
   }

   public String getPartitionFormat() {
      return this.partitionFormat;
   }

   public void setPartitionFormat(String var1) {
      this.partitionFormat = var1;
   }
}
