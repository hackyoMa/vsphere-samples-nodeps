package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostFirewallInfo",
   propOrder = {"defaultPolicy", "ruleset"}
)
public class HostFirewallInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected HostFirewallDefaultPolicy defaultPolicy;
   protected List<HostFirewallRuleset> ruleset;

   public HostFirewallDefaultPolicy getDefaultPolicy() {
      return this.defaultPolicy;
   }

   public void setDefaultPolicy(HostFirewallDefaultPolicy var1) {
      this.defaultPolicy = var1;
   }

   public List<HostFirewallRuleset> getRuleset() {
      if (this.ruleset == null) {
         this.ruleset = new ArrayList();
      }

      return this.ruleset;
   }
}
