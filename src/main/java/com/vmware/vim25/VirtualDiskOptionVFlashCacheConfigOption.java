package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDiskOptionVFlashCacheConfigOption",
   propOrder = {"cacheConsistencyType", "cacheMode", "reservationInMB", "blockSizeInKB"}
)
public class VirtualDiskOptionVFlashCacheConfigOption extends DynamicData {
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
   protected LongOption reservationInMB;
   @XmlElement(
      required = true
   )
   protected LongOption blockSizeInKB;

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

   public LongOption getReservationInMB() {
      return this.reservationInMB;
   }

   public void setReservationInMB(LongOption var1) {
      this.reservationInMB = var1;
   }

   public LongOption getBlockSizeInKB() {
      return this.blockSizeInKB;
   }

   public void setBlockSizeInKB(LongOption var1) {
      this.blockSizeInKB = var1;
   }
}
