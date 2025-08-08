package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVmfsSpec",
   propOrder = {"extent", "blockSizeMb", "majorVersion", "volumeName", "blockSize", "unmapGranularity", "unmapPriority", "unmapBandwidthSpec"}
)
public class HostVmfsSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected HostScsiDiskPartition extent;
   protected Integer blockSizeMb;
   protected int majorVersion;
   @XmlElement(
      required = true
   )
   protected String volumeName;
   protected Integer blockSize;
   protected Integer unmapGranularity;
   protected String unmapPriority;
   protected VmfsUnmapBandwidthSpec unmapBandwidthSpec;

   public HostScsiDiskPartition getExtent() {
      return this.extent;
   }

   public void setExtent(HostScsiDiskPartition var1) {
      this.extent = var1;
   }

   public Integer getBlockSizeMb() {
      return this.blockSizeMb;
   }

   public void setBlockSizeMb(Integer var1) {
      this.blockSizeMb = var1;
   }

   public int getMajorVersion() {
      return this.majorVersion;
   }

   public void setMajorVersion(int var1) {
      this.majorVersion = var1;
   }

   public String getVolumeName() {
      return this.volumeName;
   }

   public void setVolumeName(String var1) {
      this.volumeName = var1;
   }

   public Integer getBlockSize() {
      return this.blockSize;
   }

   public void setBlockSize(Integer var1) {
      this.blockSize = var1;
   }

   public Integer getUnmapGranularity() {
      return this.unmapGranularity;
   }

   public void setUnmapGranularity(Integer var1) {
      this.unmapGranularity = var1;
   }

   public String getUnmapPriority() {
      return this.unmapPriority;
   }

   public void setUnmapPriority(String var1) {
      this.unmapPriority = var1;
   }

   public VmfsUnmapBandwidthSpec getUnmapBandwidthSpec() {
      return this.unmapBandwidthSpec;
   }

   public void setUnmapBandwidthSpec(VmfsUnmapBandwidthSpec var1) {
      this.unmapBandwidthSpec = var1;
   }
}
