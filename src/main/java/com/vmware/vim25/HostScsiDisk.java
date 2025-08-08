package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostScsiDisk",
   propOrder = {"capacity", "devicePath", "ssd", "localDisk", "physicalLocation", "emulatedDIXDIFEnabled", "vsanDiskInfo", "scsiDiskType"}
)
public class HostScsiDisk extends ScsiLun {
   @XmlElement(
      required = true
   )
   protected HostDiskDimensionsLba capacity;
   @XmlElement(
      required = true
   )
   protected String devicePath;
   protected Boolean ssd;
   protected Boolean localDisk;
   protected List<String> physicalLocation;
   protected Boolean emulatedDIXDIFEnabled;
   protected VsanHostVsanDiskInfo vsanDiskInfo;
   protected String scsiDiskType;

   public HostDiskDimensionsLba getCapacity() {
      return this.capacity;
   }

   public void setCapacity(HostDiskDimensionsLba var1) {
      this.capacity = var1;
   }

   public String getDevicePath() {
      return this.devicePath;
   }

   public void setDevicePath(String var1) {
      this.devicePath = var1;
   }

   public Boolean isSsd() {
      return this.ssd;
   }

   public void setSsd(Boolean var1) {
      this.ssd = var1;
   }

   public Boolean isLocalDisk() {
      return this.localDisk;
   }

   public void setLocalDisk(Boolean var1) {
      this.localDisk = var1;
   }

   public List<String> getPhysicalLocation() {
      if (this.physicalLocation == null) {
         this.physicalLocation = new ArrayList();
      }

      return this.physicalLocation;
   }

   public Boolean isEmulatedDIXDIFEnabled() {
      return this.emulatedDIXDIFEnabled;
   }

   public void setEmulatedDIXDIFEnabled(Boolean var1) {
      this.emulatedDIXDIFEnabled = var1;
   }

   public VsanHostVsanDiskInfo getVsanDiskInfo() {
      return this.vsanDiskInfo;
   }

   public void setVsanDiskInfo(VsanHostVsanDiskInfo var1) {
      this.vsanDiskInfo = var1;
   }

   public String getScsiDiskType() {
      return this.scsiDiskType;
   }

   public void setScsiDiskType(String var1) {
      this.scsiDiskType = var1;
   }
}
