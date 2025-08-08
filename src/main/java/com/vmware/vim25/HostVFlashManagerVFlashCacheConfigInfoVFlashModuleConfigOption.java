package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVFlashManagerVFlashCacheConfigInfoVFlashModuleConfigOption",
   propOrder = {"vFlashModule", "vFlashModuleVersion", "minSupportedModuleVersion", "cacheConsistencyType", "cacheMode", "blockSizeInKBOption", "reservationInMBOption", "maxDiskSizeInKB"}
)
public class HostVFlashManagerVFlashCacheConfigInfoVFlashModuleConfigOption extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String vFlashModule;
   @XmlElement(
      required = true
   )
   protected String vFlashModuleVersion;
   @XmlElement(
      required = true
   )
   protected String minSupportedModuleVersion;
   @XmlElement(
      required = true
   )
   protected ChoiceOption cacheConsistencyType;
   @XmlElement(
      required = true
   )
   protected ChoiceOption cacheMode;
   @XmlElement(
      required = true
   )
   protected LongOption blockSizeInKBOption;
   @XmlElement(
      required = true
   )
   protected LongOption reservationInMBOption;
   protected long maxDiskSizeInKB;

   public String getVFlashModule() {
      return this.vFlashModule;
   }

   public void setVFlashModule(String var1) {
      this.vFlashModule = var1;
   }

   public String getVFlashModuleVersion() {
      return this.vFlashModuleVersion;
   }

   public void setVFlashModuleVersion(String var1) {
      this.vFlashModuleVersion = var1;
   }

   public String getMinSupportedModuleVersion() {
      return this.minSupportedModuleVersion;
   }

   public void setMinSupportedModuleVersion(String var1) {
      this.minSupportedModuleVersion = var1;
   }

   public ChoiceOption getCacheConsistencyType() {
      return this.cacheConsistencyType;
   }

   public void setCacheConsistencyType(ChoiceOption var1) {
      this.cacheConsistencyType = var1;
   }

   public ChoiceOption getCacheMode() {
      return this.cacheMode;
   }

   public void setCacheMode(ChoiceOption var1) {
      this.cacheMode = var1;
   }

   public LongOption getBlockSizeInKBOption() {
      return this.blockSizeInKBOption;
   }

   public void setBlockSizeInKBOption(LongOption var1) {
      this.blockSizeInKBOption = var1;
   }

   public LongOption getReservationInMBOption() {
      return this.reservationInMBOption;
   }

   public void setReservationInMBOption(LongOption var1) {
      this.reservationInMBOption = var1;
   }

   public long getMaxDiskSizeInKB() {
      return this.maxDiskSizeInKB;
   }

   public void setMaxDiskSizeInKB(long var1) {
      this.maxDiskSizeInKB = var1;
   }
}
