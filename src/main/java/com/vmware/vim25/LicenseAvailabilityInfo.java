package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LicenseAvailabilityInfo",
   propOrder = {"feature", "total", "available"}
)
public class LicenseAvailabilityInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected LicenseFeatureInfo feature;
   protected int total;
   protected int available;

   public LicenseFeatureInfo getFeature() {
      return this.feature;
   }

   public void setFeature(LicenseFeatureInfo var1) {
      this.feature = var1;
   }

   public int getTotal() {
      return this.total;
   }

   public void setTotal(int var1) {
      this.total = var1;
   }

   public int getAvailable() {
      return this.available;
   }

   public void setAvailable(int var1) {
      this.available = var1;
   }
}
