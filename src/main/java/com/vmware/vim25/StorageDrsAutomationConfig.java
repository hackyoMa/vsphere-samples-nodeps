package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageDrsAutomationConfig",
   propOrder = {"spaceLoadBalanceAutomationMode", "ioLoadBalanceAutomationMode", "ruleEnforcementAutomationMode", "policyEnforcementAutomationMode", "vmEvacuationAutomationMode"}
)
public class StorageDrsAutomationConfig extends DynamicData {
   protected String spaceLoadBalanceAutomationMode;
   protected String ioLoadBalanceAutomationMode;
   protected String ruleEnforcementAutomationMode;
   protected String policyEnforcementAutomationMode;
   protected String vmEvacuationAutomationMode;

   public String getSpaceLoadBalanceAutomationMode() {
      return this.spaceLoadBalanceAutomationMode;
   }

   public void setSpaceLoadBalanceAutomationMode(String var1) {
      this.spaceLoadBalanceAutomationMode = var1;
   }

   public String getIoLoadBalanceAutomationMode() {
      return this.ioLoadBalanceAutomationMode;
   }

   public void setIoLoadBalanceAutomationMode(String var1) {
      this.ioLoadBalanceAutomationMode = var1;
   }

   public String getRuleEnforcementAutomationMode() {
      return this.ruleEnforcementAutomationMode;
   }

   public void setRuleEnforcementAutomationMode(String var1) {
      this.ruleEnforcementAutomationMode = var1;
   }

   public String getPolicyEnforcementAutomationMode() {
      return this.policyEnforcementAutomationMode;
   }

   public void setPolicyEnforcementAutomationMode(String var1) {
      this.policyEnforcementAutomationMode = var1;
   }

   public String getVmEvacuationAutomationMode() {
      return this.vmEvacuationAutomationMode;
   }

   public void setVmEvacuationAutomationMode(String var1) {
      this.vmEvacuationAutomationMode = var1;
   }
}
