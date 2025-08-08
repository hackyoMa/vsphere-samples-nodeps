package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LicenseExpiredEvent",
   propOrder = {"feature"}
)
public class LicenseExpiredEvent extends Event {
   @XmlElement(
      required = true
   )
   protected LicenseFeatureInfo feature;

   public LicenseFeatureInfo getFeature() {
      return this.feature;
   }

   public void setFeature(LicenseFeatureInfo var1) {
      this.feature = var1;
   }
}
