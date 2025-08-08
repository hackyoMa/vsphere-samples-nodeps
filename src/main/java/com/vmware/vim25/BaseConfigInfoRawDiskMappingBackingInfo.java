package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "BaseConfigInfoRawDiskMappingBackingInfo",
   propOrder = {"lunUuid", "compatibilityMode"}
)
public class BaseConfigInfoRawDiskMappingBackingInfo extends BaseConfigInfoFileBackingInfo {
   @XmlElement(
      required = true
   )
   protected String lunUuid;
   @XmlElement(
      required = true
   )
   protected String compatibilityMode;

   public String getLunUuid() {
      return this.lunUuid;
   }

   public void setLunUuid(String var1) {
      this.lunUuid = var1;
   }

   public String getCompatibilityMode() {
      return this.compatibilityMode;
   }

   public void setCompatibilityMode(String var1) {
      this.compatibilityMode = var1;
   }
}
