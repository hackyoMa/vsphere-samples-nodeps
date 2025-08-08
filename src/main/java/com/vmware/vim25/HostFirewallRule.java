package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostFirewallRule",
   propOrder = {"port", "endPort", "direction", "portType", "protocol"}
)
public class HostFirewallRule extends DynamicData {
   protected int port;
   protected Integer endPort;
   @XmlElement(
      required = true
   )
   protected HostFirewallRuleDirection direction;
   protected HostFirewallRulePortType portType;
   @XmlElement(
      required = true
   )
   protected String protocol;

   public int getPort() {
      return this.port;
   }

   public void setPort(int var1) {
      this.port = var1;
   }

   public Integer getEndPort() {
      return this.endPort;
   }

   public void setEndPort(Integer var1) {
      this.endPort = var1;
   }

   public HostFirewallRuleDirection getDirection() {
      return this.direction;
   }

   public void setDirection(HostFirewallRuleDirection var1) {
      this.direction = var1;
   }

   public HostFirewallRulePortType getPortType() {
      return this.portType;
   }

   public void setPortType(HostFirewallRulePortType var1) {
      this.portType = var1;
   }

   public String getProtocol() {
      return this.protocol;
   }

   public void setProtocol(String var1) {
      this.protocol = var1;
   }
}
