package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmfsDatastoreInfo",
   propOrder = {"maxPhysicalRDMFileSize", "maxVirtualRDMFileSize", "vmfs"}
)
public class VmfsDatastoreInfo extends DatastoreInfo {
   protected Long maxPhysicalRDMFileSize;
   protected Long maxVirtualRDMFileSize;
   protected HostVmfsVolume vmfs;

   public Long getMaxPhysicalRDMFileSize() {
      return this.maxPhysicalRDMFileSize;
   }

   public void setMaxPhysicalRDMFileSize(Long var1) {
      this.maxPhysicalRDMFileSize = var1;
   }

   public Long getMaxVirtualRDMFileSize() {
      return this.maxVirtualRDMFileSize;
   }

   public void setMaxVirtualRDMFileSize(Long var1) {
      this.maxVirtualRDMFileSize = var1;
   }

   public HostVmfsVolume getVmfs() {
      return this.vmfs;
   }

   public void setVmfs(HostVmfsVolume var1) {
      this.vmfs = var1;
   }
}
