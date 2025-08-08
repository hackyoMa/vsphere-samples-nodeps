package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanHostConfigInfoNetworkInfoPortConfig",
   propOrder = {"ipConfig", "device"}
)
public class VsanHostConfigInfoNetworkInfoPortConfig extends DynamicData {
   protected VsanHostIpConfig ipConfig;
   @XmlElement(
      required = true
   )
   protected String device;

   public VsanHostIpConfig getIpConfig() {
      return this.ipConfig;
   }

   public void setIpConfig(VsanHostIpConfig var1) {
      this.ipConfig = var1;
   }

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
   }
}
