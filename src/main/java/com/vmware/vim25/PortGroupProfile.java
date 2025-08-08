package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PortGroupProfile",
   propOrder = {"key", "name", "vlan", "vswitch", "networkPolicy"}
)
@XmlSeeAlso({HostPortGroupProfile.class, ServiceConsolePortGroupProfile.class, VmPortGroupProfile.class})
public class PortGroupProfile extends ApplyProfile {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected VlanProfile vlan;
   @XmlElement(
      required = true
   )
   protected VirtualSwitchSelectionProfile vswitch;
   @XmlElement(
      required = true
   )
   protected NetworkPolicyProfile networkPolicy;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public VlanProfile getVlan() {
      return this.vlan;
   }

   public void setVlan(VlanProfile var1) {
      this.vlan = var1;
   }

   public VirtualSwitchSelectionProfile getVswitch() {
      return this.vswitch;
   }

   public void setVswitch(VirtualSwitchSelectionProfile var1) {
      this.vswitch = var1;
   }

   public NetworkPolicyProfile getNetworkPolicy() {
      return this.networkPolicy;
   }

   public void setNetworkPolicy(NetworkPolicyProfile var1) {
      this.networkPolicy = var1;
   }
}
