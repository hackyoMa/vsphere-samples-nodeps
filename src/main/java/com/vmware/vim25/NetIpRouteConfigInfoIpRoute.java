package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NetIpRouteConfigInfoIpRoute",
   propOrder = {"network", "prefixLength", "gateway"}
)
public class NetIpRouteConfigInfoIpRoute extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String network;
   protected int prefixLength;
   @XmlElement(
      required = true
   )
   protected NetIpRouteConfigInfoGateway gateway;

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

   public NetIpRouteConfigInfoGateway getGateway() {
      return this.gateway;
   }

   public void setGateway(NetIpRouteConfigInfoGateway var1) {
      this.gateway = var1;
   }
}
