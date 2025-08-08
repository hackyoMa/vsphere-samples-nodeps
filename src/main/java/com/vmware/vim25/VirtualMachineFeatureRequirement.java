package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineFeatureRequirement",
   propOrder = {"key", "featureName", "value"}
)
public class VirtualMachineFeatureRequirement extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String featureName;
   @XmlElement(
      required = true
   )
   protected String value;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getFeatureName() {
      return this.featureName;
   }

   public void setFeatureName(String var1) {
      this.featureName = var1;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String var1) {
      this.value = var1;
   }
}
