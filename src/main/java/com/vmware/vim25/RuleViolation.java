package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RuleViolation",
   propOrder = {"host", "rule"}
)
public class RuleViolation extends VmConfigFault {
   protected ManagedObjectReference host;
   protected ClusterRuleInfo rule;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public ClusterRuleInfo getRule() {
      return this.rule;
   }

   public void setRule(ClusterRuleInfo var1) {
      this.rule = var1;
   }
}
