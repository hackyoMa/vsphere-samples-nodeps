package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmfsDatastoreExpandSpec",
   propOrder = {"partition", "extent"}
)
public class VmfsDatastoreExpandSpec extends VmfsDatastoreSpec {
   @XmlElement(
      required = true
   )
   protected HostDiskPartitionSpec partition;
   @XmlElement(
      required = true
   )
   protected HostScsiDiskPartition extent;

   public HostDiskPartitionSpec getPartition() {
      return this.partition;
   }

   public void setPartition(HostDiskPartitionSpec var1) {
      this.partition = var1;
   }

   public HostScsiDiskPartition getExtent() {
      return this.extent;
   }

   public void setExtent(HostScsiDiskPartition var1) {
      this.extent = var1;
   }
}
