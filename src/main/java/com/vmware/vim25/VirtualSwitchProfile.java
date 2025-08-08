package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualSwitchProfile",
   propOrder = {"key", "name", "link", "numPorts", "networkPolicy"}
)
public class VirtualSwitchProfile extends ApplyProfile {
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
   protected LinkProfile link;
   @XmlElement(
      required = true
   )
   protected NumPortsProfile numPorts;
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

   public LinkProfile getLink() {
      return this.link;
   }

   public void setLink(LinkProfile var1) {
      this.link = var1;
   }

   public NumPortsProfile getNumPorts() {
      return this.numPorts;
   }

   public void setNumPorts(NumPortsProfile var1) {
      this.numPorts = var1;
   }

   public NetworkPolicyProfile getNetworkPolicy() {
      return this.networkPolicy;
   }

   public void setNetworkPolicy(NetworkPolicyProfile var1) {
      this.networkPolicy = var1;
   }
}
