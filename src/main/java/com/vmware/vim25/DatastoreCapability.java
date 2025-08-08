package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DatastoreCapability",
   propOrder = {"directoryHierarchySupported", "rawDiskMappingsSupported", "perFileThinProvisioningSupported", "storageIORMSupported", "nativeSnapshotSupported", "topLevelDirectoryCreateSupported", "seSparseSupported", "vmfsSparseSupported", "vsanSparseSupported", "upitSupported", "vmdkExpandSupported"}
)
public class DatastoreCapability extends DynamicData {
   protected boolean directoryHierarchySupported;
   protected boolean rawDiskMappingsSupported;
   protected boolean perFileThinProvisioningSupported;
   protected Boolean storageIORMSupported;
   protected Boolean nativeSnapshotSupported;
   protected Boolean topLevelDirectoryCreateSupported;
   protected Boolean seSparseSupported;
   protected Boolean vmfsSparseSupported;
   protected Boolean vsanSparseSupported;
   protected Boolean upitSupported;
   protected Boolean vmdkExpandSupported;

   public boolean isDirectoryHierarchySupported() {
      return this.directoryHierarchySupported;
   }

   public void setDirectoryHierarchySupported(boolean var1) {
      this.directoryHierarchySupported = var1;
   }

   public boolean isRawDiskMappingsSupported() {
      return this.rawDiskMappingsSupported;
   }

   public void setRawDiskMappingsSupported(boolean var1) {
      this.rawDiskMappingsSupported = var1;
   }

   public boolean isPerFileThinProvisioningSupported() {
      return this.perFileThinProvisioningSupported;
   }

   public void setPerFileThinProvisioningSupported(boolean var1) {
      this.perFileThinProvisioningSupported = var1;
   }

   public Boolean isStorageIORMSupported() {
      return this.storageIORMSupported;
   }

   public void setStorageIORMSupported(Boolean var1) {
      this.storageIORMSupported = var1;
   }

   public Boolean isNativeSnapshotSupported() {
      return this.nativeSnapshotSupported;
   }

   public void setNativeSnapshotSupported(Boolean var1) {
      this.nativeSnapshotSupported = var1;
   }

   public Boolean isTopLevelDirectoryCreateSupported() {
      return this.topLevelDirectoryCreateSupported;
   }

   public void setTopLevelDirectoryCreateSupported(Boolean var1) {
      this.topLevelDirectoryCreateSupported = var1;
   }

   public Boolean isSeSparseSupported() {
      return this.seSparseSupported;
   }

   public void setSeSparseSupported(Boolean var1) {
      this.seSparseSupported = var1;
   }

   public Boolean isVmfsSparseSupported() {
      return this.vmfsSparseSupported;
   }

   public void setVmfsSparseSupported(Boolean var1) {
      this.vmfsSparseSupported = var1;
   }

   public Boolean isVsanSparseSupported() {
      return this.vsanSparseSupported;
   }

   public void setVsanSparseSupported(Boolean var1) {
      this.vsanSparseSupported = var1;
   }

   public Boolean isUpitSupported() {
      return this.upitSupported;
   }

   public void setUpitSupported(Boolean var1) {
      this.upitSupported = var1;
   }

   public Boolean isVmdkExpandSupported() {
      return this.vmdkExpandSupported;
   }

   public void setVmdkExpandSupported(Boolean var1) {
      this.vmdkExpandSupported = var1;
   }
}
