package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostIpRouteEntry",
   propOrder = {"network", "prefixLength", "gateway", "deviceName"}
)
public class HostIpRouteEntry extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String network;
   protected int prefixLength;
   @XmlElement(
      required = true
   )
   protected String gateway;
   protected String deviceName;

   public String getNetwork() {
      return this.network;
   }

   public void setNetwork(String var1) {
      this.network = var1;
   }

   public int getPrefixLength() {
      return this.prefixLength;
   }

   public void setPrefixLength(int var1) {
      this.prefixLength = var1;
   }

   public String getGateway() {
      return this.gateway;
   }

   public void setGateway(String var1) {
      this.gateway = var1;
   }

   public String getDeviceName() {
      return this.deviceName;
   }

   public void setDeviceName(String var1) {
      this.deviceName = var1;
   }
}
