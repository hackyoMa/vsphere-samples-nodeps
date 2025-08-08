package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSHostLocalPortInfo",
   propOrder = {"switchUuid", "portKey", "setting", "vnic"}
)
public class DVSHostLocalPortInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String switchUuid;
   @XmlElement(
      required = true
   )
   protected String portKey;
   @XmlElement(
      required = true
   )
   protected DVPortSetting setting;
   @XmlElement(
      required = true
   )
   protected String vnic;

   public String getSwitchUuid() {
      return this.switchUuid;
   }

   public void setSwitchUuid(String var1) {
      this.switchUuid = var1;
   }

   public String getPortKey() {
      return this.portKey;
   }

   public void setPortKey(String var1) {
      this.portKey = var1;
   }

   public DVPortSetting getSetting() {
      return this.setting;
   }

   public void setSetting(DVPortSetting var1) {
      this.setting = var1;
   }

   public String getVnic() {
      return this.vnic;
   }

   public void setVnic(String var1) {
      this.vnic = var1;
   }
}
