package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanPolicyCost",
   propOrder = {"changeDataSize", "currentDataSize", "tempDataSize", "copyDataSize", "changeFlashReadCacheSize", "currentFlashReadCacheSize", "currentDiskSpaceToAddressSpaceRatio", "diskSpaceToAddressSpaceRatio"}
)
public class VsanPolicyCost extends DynamicData {
   protected Long changeDataSize;
   protected Long currentDataSize;
   protected Long tempDataSize;
   protected Long copyDataSize;
   protected Long changeFlashReadCacheSize;
   protected Long currentFlashReadCacheSize;
   protected Float currentDiskSpaceToAddressSpaceRatio;
   protected Float diskSpaceToAddressSpaceRatio;

   public Long getChangeDataSize() {
      return this.changeDataSize;
   }

   public void setChangeDataSize(Long var1) {
      this.changeDataSize = var1;
   }

   public Long getCurrentDataSize() {
      return this.currentDataSize;
   }

   public void setCurrentDataSize(Long var1) {
      this.currentDataSize = var1;
   }

   public Long getTempDataSize() {
      return this.tempDataSize;
   }

   public void setTempDataSize(Long var1) {
      this.tempDataSize = var1;
   }

   public Long getCopyDataSize() {
      return this.copyDataSize;
   }

   public void setCopyDataSize(Long var1) {
      this.copyDataSize = var1;
   }

   public Long getChangeFlashReadCacheSize() {
      return this.changeFlashReadCacheSize;
   }

   public void setChangeFlashReadCacheSize(Long var1) {
      this.changeFlashReadCacheSize = var1;
   }

   public Long getCurrentFlashReadCacheSize() {
      return this.currentFlashReadCacheSize;
   }

   public void setCurrentFlashReadCacheSize(Long var1) {
      this.currentFlashReadCacheSize = var1;
   }

   public Float getCurrentDiskSpaceToAddressSpaceRatio() {
      return this.currentDiskSpaceToAddressSpaceRatio;
   }

   public void setCurrentDiskSpaceToAddressSpaceRatio(Float var1) {
      this.currentDiskSpaceToAddressSpaceRatio = var1;
   }

   public Float getDiskSpaceToAddressSpaceRatio() {
      return this.diskSpaceToAddressSpaceRatio;
   }

   public void setDiskSpaceToAddressSpaceRatio(Float var1) {
      this.diskSpaceToAddressSpaceRatio = var1;
   }
}
