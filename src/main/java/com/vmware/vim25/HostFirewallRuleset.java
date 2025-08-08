package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostFirewallRuleset",
   propOrder = {"key", "label", "required", "rule", "service", "enabled", "allowedHosts"}
)
public class HostFirewallRuleset extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String label;
   protected boolean required;
   @XmlElement(
      required = true
   )
   protected List<HostFirewallRule> rule;
   protected String service;
   protected boolean enabled;
   protected HostFirewallRulesetIpList allowedHosts;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getLabel() {
      return this.label;
   }

   public void setLabel(String var1) {
      this.label = var1;
   }

   public boolean isRequired() {
      return this.required;
   }

   public void setRequired(boolean var1) {
      this.required = var1;
   }

   public List<HostFirewallRule> getRule() {
      if (this.rule == null) {
         this.rule = new ArrayList();
      }

      return this.rule;
   }

   public String getService() {
      return this.service;
   }

   public void setService(String var1) {
      this.service = var1;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public HostFirewallRulesetIpList getAllowedHosts() {
      return this.allowedHosts;
   }

   public void setAllowedHosts(HostFirewallRulesetIpList var1) {
      this.allowedHosts = var1;
   }
}
