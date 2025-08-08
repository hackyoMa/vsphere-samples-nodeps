package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmwareUplinkPortTeamingPolicy",
   propOrder = {"policy", "reversePolicy", "notifySwitches", "rollingOrder", "failureCriteria", "uplinkPortOrder"}
)
public class VmwareUplinkPortTeamingPolicy extends InheritablePolicy {
   protected StringPolicy policy;
   protected BoolPolicy reversePolicy;
   protected BoolPolicy notifySwitches;
   protected BoolPolicy rollingOrder;
   protected DVSFailureCriteria failureCriteria;
   protected VMwareUplinkPortOrderPolicy uplinkPortOrder;

   public StringPolicy getPolicy() {
      return this.policy;
   }

   public void setPolicy(StringPolicy var1) {
      this.policy = var1;
   }

   public BoolPolicy getReversePolicy() {
      return this.reversePolicy;
   }

   public void setReversePolicy(BoolPolicy var1) {
      this.reversePolicy = var1;
   }

   public BoolPolicy getNotifySwitches() {
      return this.notifySwitches;
   }

   public void setNotifySwitches(BoolPolicy var1) {
      this.notifySwitches = var1;
   }

   public BoolPolicy getRollingOrder() {
      return this.rollingOrder;
   }

   public void setRollingOrder(BoolPolicy var1) {
      this.rollingOrder = var1;
   }

   public DVSFailureCriteria getFailureCriteria() {
      return this.failureCriteria;
   }

   public void setFailureCriteria(DVSFailureCriteria var1) {
      this.failureCriteria = var1;
   }

   public VMwareUplinkPortOrderPolicy getUplinkPortOrder() {
      return this.uplinkPortOrder;
   }

   public void setUplinkPortOrder(VMwareUplinkPortOrderPolicy var1) {
      this.uplinkPortOrder = var1;
   }
}
