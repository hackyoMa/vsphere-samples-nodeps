package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmfsDatastoreCreateSpec",
   propOrder = {"partition", "vmfs", "extent"}
)
public class VmfsDatastoreCreateSpec extends VmfsDatastoreSpec {
   @XmlElement(
      required = true
   )
   protected HostDiskPartitionSpec partition;
   @XmlElement(
      required = true
   )
   protected HostVmfsSpec vmfs;
   protected List<HostScsiDiskPartition> extent;

   public HostDiskPartitionSpec getPartition() {
      return this.partition;
   }

   public void setPartition(HostDiskPartitionSpec var1) {
      this.partition = var1;
   }

   public HostVmfsSpec getVmfs() {
      return this.vmfs;
   }

   public void setVmfs(HostVmfsSpec var1) {
      this.vmfs = var1;
   }

   public List<HostScsiDiskPartition> getExtent() {
      if (this.extent == null) {
         this.extent = new ArrayList();
      }

      return this.extent;
   }
}
