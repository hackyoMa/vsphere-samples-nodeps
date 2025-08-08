package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNicTeamingPolicy",
   propOrder = {"policy", "reversePolicy", "notifySwitches", "rollingOrder", "failureCriteria", "nicOrder"}
)
public class HostNicTeamingPolicy extends DynamicData {
   protected String policy;
   protected Boolean reversePolicy;
   protected Boolean notifySwitches;
   protected Boolean rollingOrder;
   protected HostNicFailureCriteria failureCriteria;
   protected HostNicOrderPolicy nicOrder;

   public String getPolicy() {
      return this.policy;
   }

   public void setPolicy(String var1) {
      this.policy = var1;
   }

   public Boolean isReversePolicy() {
      return this.reversePolicy;
   }

   public void setReversePolicy(Boolean var1) {
      this.reversePolicy = var1;
   }

   public Boolean isNotifySwitches() {
      return this.notifySwitches;
   }

   public void setNotifySwitches(Boolean var1) {
      this.notifySwitches = var1;
   }

   public Boolean isRollingOrder() {
      return this.rollingOrder;
   }

   public void setRollingOrder(Boolean var1) {
      this.rollingOrder = var1;
   }

   public HostNicFailureCriteria getFailureCriteria() {
      return this.failureCriteria;
   }

   public void setFailureCriteria(HostNicFailureCriteria var1) {
      this.failureCriteria = var1;
   }

   public HostNicOrderPolicy getNicOrder() {
      return this.nicOrder;
   }

   public void setNicOrder(HostNicOrderPolicy var1) {
      this.nicOrder = var1;
   }
}
