package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LicenseReservationInfo",
   propOrder = {"key", "state", "required"}
)
public class LicenseReservationInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected LicenseReservationInfoState state;
   protected int required;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public LicenseReservationInfoState getState() {
      return this.state;
   }

   public void setState(LicenseReservationInfoState var1) {
      this.state = var1;
   }

   public int getRequired() {
      return this.required;
   }

   public void setRequired(int var1) {
      this.required = var1;
   }
}
