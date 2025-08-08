package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVmfsVolume",
   propOrder = {"blockSizeMb", "blockSize", "unmapGranularity", "unmapPriority", "unmapBandwidthSpec", "maxBlocks", "majorVersion", "version", "uuid", "extent", "vmfsUpgradable", "forceMountedInfo", "ssd", "local", "scsiDiskType"}
)
public class HostVmfsVolume extends HostFileSystemVolume {
   protected int blockSizeMb;
   protected Integer blockSize;
   protected Integer unmapGranularity;
   protected String unmapPriority;
   protected VmfsUnmapBandwidthSpec unmapBandwidthSpec;
   protected int maxBlocks;
   protected int majorVersion;
   @XmlElement(
      required = true
   )
   protected String version;
   @XmlElement(
      required = true
   )
   protected String uuid;
   @XmlElement(
      required = true
   )
   protected List<HostScsiDiskPartition> extent;
   protected boolean vmfsUpgradable;
   protected HostForceMountedInfo forceMountedInfo;
   protected Boolean ssd;
   protected Boolean local;
   protected String scsiDiskType;

   public int getBlockSizeMb() {
      return this.blockSizeMb;
   }

   public void setBlockSizeMb(int var1) {
      this.blockSizeMb = var1;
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

   public int getMaxBlocks() {
      return this.maxBlocks;
   }

   public void setMaxBlocks(int var1) {
      this.maxBlocks = var1;
   }

   public int getMajorVersion() {
      return this.majorVersion;
   }

   public void setMajorVersion(int var1) {
      this.majorVersion = var1;
   }

   public String getVersion() {
      return this.version;
   }

   public void setVersion(String var1) {
      this.version = var1;
   }

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public List<HostScsiDiskPartition> getExtent() {
      if (this.extent == null) {
         this.extent = new ArrayList();
      }

      return this.extent;
   }

   public boolean isVmfsUpgradable() {
      return this.vmfsUpgradable;
   }

   public void setVmfsUpgradable(boolean var1) {
      this.vmfsUpgradable = var1;
   }

   public HostForceMountedInfo getForceMountedInfo() {
      return this.forceMountedInfo;
   }

   public void setForceMountedInfo(HostForceMountedInfo var1) {
      this.forceMountedInfo = var1;
   }

   public Boolean isSsd() {
      return this.ssd;
   }

   public void setSsd(Boolean var1) {
      this.ssd = var1;
   }

   public Boolean isLocal() {
      return this.local;
   }

   public void setLocal(Boolean var1) {
      this.local = var1;
   }

   public String getScsiDiskType() {
      return this.scsiDiskType;
   }

   public void setScsiDiskType(String var1) {
      this.scsiDiskType = var1;
   }
}
