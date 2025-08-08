package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NetIpRouteConfigSpecIpRouteSpec",
   propOrder = {"network", "prefixLength", "gateway", "operation"}
)
public class NetIpRouteConfigSpecIpRouteSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String network;
   protected int prefixLength;
   @XmlElement(
      required = true
   )
   protected NetIpRouteConfigSpecGatewaySpec gateway;
   @XmlElement(
      required = true
   )
   protected String operation;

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

   public NetIpRouteConfigSpecGatewaySpec getGateway() {
      return this.gateway;
   }

   public void setGateway(NetIpRouteConfigSpecGatewaySpec var1) {
      this.gateway = var1;
   }

   public String getOperation() {
      return this.operation;
   }

   public void setOperation(String var1) {
      this.operation = var1;
   }
}
