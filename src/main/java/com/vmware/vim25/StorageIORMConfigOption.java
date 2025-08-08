package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageIORMConfigOption",
   propOrder = {"enabledOption", "congestionThresholdOption", "statsCollectionEnabledOption", "reservationEnabledOption"}
)
public class StorageIORMConfigOption extends DynamicData {
   @XmlElement(
      required = true
   )
   protected BoolOption enabledOption;
   @XmlElement(
      required = true
   )
   protected IntOption congestionThresholdOption;
   protected BoolOption statsCollectionEnabledOption;
   protected BoolOption reservationEnabledOption;

   public BoolOption getEnabledOption() {
      return this.enabledOption;
   }

   public void setEnabledOption(BoolOption var1) {
      this.enabledOption = var1;
   }

   public IntOption getCongestionThresholdOption() {
      return this.congestionThresholdOption;
   }

   public void setCongestionThresholdOption(IntOption var1) {
      this.congestionThresholdOption = var1;
   }

   public BoolOption getStatsCollectionEnabledOption() {
      return this.statsCollectionEnabledOption;
   }

   public void setStatsCollectionEnabledOption(BoolOption var1) {
      this.statsCollectionEnabledOption = var1;
   }

   public BoolOption getReservationEnabledOption() {
      return this.reservationEnabledOption;
   }

   public void setReservationEnabledOption(BoolOption var1) {
      this.reservationEnabledOption = var1;
   }
}
