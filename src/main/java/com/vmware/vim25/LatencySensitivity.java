package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LatencySensitivity",
   propOrder = {"level", "sensitivity"}
)
public class LatencySensitivity extends DynamicData {
   @XmlElement(
      required = true
   )
   protected LatencySensitivitySensitivityLevel level;
   protected Integer sensitivity;

   public LatencySensitivitySensitivityLevel getLevel() {
      return this.level;
   }

   public void setLevel(LatencySensitivitySensitivityLevel var1) {
      this.level = var1;
   }

   public Integer getSensitivity() {
      return this.sensitivity;
   }

   public void setSensitivity(Integer var1) {
      this.sensitivity = var1;
   }
}
