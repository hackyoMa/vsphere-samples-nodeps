package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostFirewallConfigRuleSetConfig",
   propOrder = {"rulesetId", "enabled", "allowedHosts"}
)
public class HostFirewallConfigRuleSetConfig extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String rulesetId;
   protected boolean enabled;
   protected HostFirewallRulesetIpList allowedHosts;

   public String getRulesetId() {
      return this.rulesetId;
   }

   public void setRulesetId(String var1) {
      this.rulesetId = var1;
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
