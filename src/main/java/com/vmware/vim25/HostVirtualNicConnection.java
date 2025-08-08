package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVirtualNicConnection",
   propOrder = {"portgroup", "dvPort", "opNetwork"}
)
public class HostVirtualNicConnection extends DynamicData {
   protected String portgroup;
   protected DistributedVirtualSwitchPortConnection dvPort;
   protected HostVirtualNicOpaqueNetworkSpec opNetwork;

   public String getPortgroup() {
      return this.portgroup;
   }

   public void setPortgroup(String var1) {
      this.portgroup = var1;
   }

   public DistributedVirtualSwitchPortConnection getDvPort() {
      return this.dvPort;
   }

   public void setDvPort(DistributedVirtualSwitchPortConnection var1) {
      this.dvPort = var1;
   }

   public HostVirtualNicOpaqueNetworkSpec getOpNetwork() {
      return this.opNetwork;
   }

   public void setOpNetwork(HostVirtualNicOpaqueNetworkSpec var1) {
      this.opNetwork = var1;
   }
}
