package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostIpRouteConfigSpec",
   propOrder = {"gatewayDeviceConnection", "ipV6GatewayDeviceConnection"}
)
public class HostIpRouteConfigSpec extends HostIpRouteConfig {
   protected HostVirtualNicConnection gatewayDeviceConnection;
   protected HostVirtualNicConnection ipV6GatewayDeviceConnection;

   public HostVirtualNicConnection getGatewayDeviceConnection() {
      return this.gatewayDeviceConnection;
   }

   public void setGatewayDeviceConnection(HostVirtualNicConnection var1) {
      this.gatewayDeviceConnection = var1;
   }

   public HostVirtualNicConnection getIpV6GatewayDeviceConnection() {
      return this.ipV6GatewayDeviceConnection;
   }

   public void setIpV6GatewayDeviceConnection(HostVirtualNicConnection var1) {
      this.ipV6GatewayDeviceConnection = var1;
   }
}
