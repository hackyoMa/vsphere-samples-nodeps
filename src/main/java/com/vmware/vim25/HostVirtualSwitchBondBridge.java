package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostVirtualSwitchBondBridge",
   propOrder = {"nicDevice", "beacon", "linkDiscoveryProtocolConfig"}
)
public class HostVirtualSwitchBondBridge extends HostVirtualSwitchBridge {
   @XmlElement(
      required = true
   )
   protected List<String> nicDevice;
   protected HostVirtualSwitchBeaconConfig beacon;
   protected LinkDiscoveryProtocolConfig linkDiscoveryProtocolConfig;

   public List<String> getNicDevice() {
      if (this.nicDevice == null) {
         this.nicDevice = new ArrayList();
      }

      return this.nicDevice;
   }

   public HostVirtualSwitchBeaconConfig getBeacon() {
      return this.beacon;
   }

   public void setBeacon(HostVirtualSwitchBeaconConfig var1) {
      this.beacon = var1;
   }

   public LinkDiscoveryProtocolConfig getLinkDiscoveryProtocolConfig() {
      return this.linkDiscoveryProtocolConfig;
   }

   public void setLinkDiscoveryProtocolConfig(LinkDiscoveryProtocolConfig var1) {
      this.linkDiscoveryProtocolConfig = var1;
   }
}
