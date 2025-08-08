package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualEthernetCardOpaqueNetworkBackingInfo",
   propOrder = {"opaqueNetworkId", "opaqueNetworkType"}
)
public class VirtualEthernetCardOpaqueNetworkBackingInfo extends VirtualDeviceBackingInfo {
   @XmlElement(
      required = true
   )
   protected String opaqueNetworkId;
   @XmlElement(
      required = true
   )
   protected String opaqueNetworkType;

   public String getOpaqueNetworkId() {
      return this.opaqueNetworkId;
   }

   public void setOpaqueNetworkId(String var1) {
      this.opaqueNetworkId = var1;
   }

   public String getOpaqueNetworkType() {
      return this.opaqueNetworkType;
   }

   public void setOpaqueNetworkType(String var1) {
      this.opaqueNetworkType = var1;
   }
}
