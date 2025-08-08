package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "WitnessNodeInfo",
   propOrder = {"ipSettings", "biosUuid"}
)
public class WitnessNodeInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected CustomizationIPSettings ipSettings;
   protected String biosUuid;

   public CustomizationIPSettings getIpSettings() {
      return this.ipSettings;
   }

   public void setIpSettings(CustomizationIPSettings var1) {
      this.ipSettings = var1;
   }

   public String getBiosUuid() {
      return this.biosUuid;
   }

   public void setBiosUuid(String var1) {
      this.biosUuid = var1;
   }
}
