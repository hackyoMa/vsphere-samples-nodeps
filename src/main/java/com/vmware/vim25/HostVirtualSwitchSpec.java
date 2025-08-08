package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVirtualSwitchSpec",
   propOrder = {"numPorts", "bridge", "policy", "mtu"}
)
public class HostVirtualSwitchSpec extends DynamicData {
   protected int numPorts;
   protected HostVirtualSwitchBridge bridge;
   protected HostNetworkPolicy policy;
   protected Integer mtu;

   public int getNumPorts() {
      return this.numPorts;
   }

   public void setNumPorts(int var1) {
      this.numPorts = var1;
   }

   public HostVirtualSwitchBridge getBridge() {
      return this.bridge;
   }

   public void setBridge(HostVirtualSwitchBridge var1) {
      this.bridge = var1;
   }

   public HostNetworkPolicy getPolicy() {
      return this.policy;
   }

   public void setPolicy(HostNetworkPolicy var1) {
      this.policy = var1;
   }

   public Integer getMtu() {
      return this.mtu;
   }

   public void setMtu(Integer var1) {
      this.mtu = var1;
   }
}
