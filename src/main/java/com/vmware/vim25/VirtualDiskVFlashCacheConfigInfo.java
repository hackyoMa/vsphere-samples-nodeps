package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskVFlashCacheConfigInfo",
   propOrder = {"vFlashModule", "reservationInMB", "cacheConsistencyType", "cacheMode", "blockSizeInKB"}
)
public class VirtualDiskVFlashCacheConfigInfo extends DynamicData {
   protected String vFlashModule;
   protected Long reservationInMB;
   protected String cacheConsistencyType;
   protected String cacheMode;
   protected Long blockSizeInKB;

   public String getVFlashModule() {
      return this.vFlashModule;
   }

   public void setVFlashModule(String var1) {
      this.vFlashModule = var1;
   }

   public Long getReservationInMB() {
      return this.reservationInMB;
   }

   public void setReservationInMB(Long var1) {
      this.reservationInMB = var1;
   }

   public String getCacheConsistencyType() {
      return this.cacheConsistencyType;
   }

   public void setCacheConsistencyType(String var1) {
      this.cacheConsistencyType = var1;
   }

   public String getCacheMode() {
      return this.cacheMode;
   }

   public void setCacheMode(String var1) {
      this.cacheMode = var1;
   }

   public Long getBlockSizeInKB() {
      return this.blockSizeInKB;
   }

   public void setBlockSizeInKB(Long var1) {
      this.blockSizeInKB = var1;
   }
}
