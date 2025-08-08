package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineDatastoreInfo",
   propOrder = {"datastore", "capability", "maxFileSize", "maxVirtualDiskCapacity", "maxPhysicalRDMFileSize", "maxVirtualRDMFileSize", "mode", "vStorageSupport"}
)
public class VirtualMachineDatastoreInfo extends VirtualMachineTargetInfo {
   @XmlElement(
      required = true
   )
   protected DatastoreSummary datastore;
   @XmlElement(
      required = true
   )
   protected DatastoreCapability capability;
   protected long maxFileSize;
   protected Long maxVirtualDiskCapacity;
   protected Long maxPhysicalRDMFileSize;
   protected Long maxVirtualRDMFileSize;
   @XmlElement(
      required = true
   )
   protected String mode;
   protected String vStorageSupport;

   public DatastoreSummary getDatastore() {
      return this.datastore;
   }

   public void setDatastore(DatastoreSummary var1) {
      this.datastore = var1;
   }

   public DatastoreCapability getCapability() {
      return this.capability;
   }

   public void setCapability(DatastoreCapability var1) {
      this.capability = var1;
   }

   public long getMaxFileSize() {
      return this.maxFileSize;
   }

   public void setMaxFileSize(long var1) {
      this.maxFileSize = var1;
   }

   public Long getMaxVirtualDiskCapacity() {
      return this.maxVirtualDiskCapacity;
   }

   public void setMaxVirtualDiskCapacity(Long var1) {
      this.maxVirtualDiskCapacity = var1;
   }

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

   public String getMode() {
      return this.mode;
   }

   public void setMode(String var1) {
      this.mode = var1;
   }

   public String getVStorageSupport() {
      return this.vStorageSupport;
   }

   public void setVStorageSupport(String var1) {
      this.vStorageSupport = var1;
   }
}
