package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostUnresolvedVmfsExtent",
   propOrder = {"device", "devicePath", "vmfsUuid", "isHeadExtent", "ordinal", "startBlock", "endBlock", "reason"}
)
public class HostUnresolvedVmfsExtent extends DynamicData {
   @XmlElement(
      required = true
   )
   protected HostScsiDiskPartition device;
   @XmlElement(
      required = true
   )
   protected String devicePath;
   @XmlElement(
      required = true
   )
   protected String vmfsUuid;
   protected boolean isHeadExtent;
   protected int ordinal;
   protected int startBlock;
   protected int endBlock;
   @XmlElement(
      required = true
   )
   protected String reason;

   public HostScsiDiskPartition getDevice() {
      return this.device;
   }

   public void setDevice(HostScsiDiskPartition var1) {
      this.device = var1;
   }

   public String getDevicePath() {
      return this.devicePath;
   }

   public void setDevicePath(String var1) {
      this.devicePath = var1;
   }

   public String getVmfsUuid() {
      return this.vmfsUuid;
   }

   public void setVmfsUuid(String var1) {
      this.vmfsUuid = var1;
   }

   public boolean isIsHeadExtent() {
      return this.isHeadExtent;
   }

   public void setIsHeadExtent(boolean var1) {
      this.isHeadExtent = var1;
   }

   public int getOrdinal() {
      return this.ordinal;
   }

   public void setOrdinal(int var1) {
      this.ordinal = var1;
   }

   public int getStartBlock() {
      return this.startBlock;
   }

   public void setStartBlock(int var1) {
      this.startBlock = var1;
   }

   public int getEndBlock() {
      return this.endBlock;
   }

   public void setEndBlock(int var1) {
      this.endBlock = var1;
   }

   public String getReason() {
      return this.reason;
   }

   public void setReason(String var1) {
      this.reason = var1;
   }
}
