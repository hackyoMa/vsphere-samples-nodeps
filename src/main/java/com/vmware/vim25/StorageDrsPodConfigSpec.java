package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "StorageDrsPodConfigSpec",
   propOrder = {"enabled", "ioLoadBalanceEnabled", "defaultVmBehavior", "loadBalanceInterval", "defaultIntraVmAffinity", "spaceLoadBalanceConfig", "ioLoadBalanceConfig", "automationOverrides", "rule", "option"}
)
public class StorageDrsPodConfigSpec extends DynamicData {
   protected Boolean enabled;
   protected Boolean ioLoadBalanceEnabled;
   protected String defaultVmBehavior;
   protected Integer loadBalanceInterval;
   protected Boolean defaultIntraVmAffinity;
   protected StorageDrsSpaceLoadBalanceConfig spaceLoadBalanceConfig;
   protected StorageDrsIoLoadBalanceConfig ioLoadBalanceConfig;
   protected StorageDrsAutomationConfig automationOverrides;
   protected List<ClusterRuleSpec> rule;
   protected List<StorageDrsOptionSpec> option;

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public Boolean isIoLoadBalanceEnabled() {
      return this.ioLoadBalanceEnabled;
   }

   public void setIoLoadBalanceEnabled(Boolean var1) {
      this.ioLoadBalanceEnabled = var1;
   }

   public String getDefaultVmBehavior() {
      return this.defaultVmBehavior;
   }

   public void setDefaultVmBehavior(String var1) {
      this.defaultVmBehavior = var1;
   }

   public Integer getLoadBalanceInterval() {
      return this.loadBalanceInterval;
   }

   public void setLoadBalanceInterval(Integer var1) {
      this.loadBalanceInterval = var1;
   }

   public Boolean isDefaultIntraVmAffinity() {
      return this.defaultIntraVmAffinity;
   }

   public void setDefaultIntraVmAffinity(Boolean var1) {
      this.defaultIntraVmAffinity = var1;
   }

   public StorageDrsSpaceLoadBalanceConfig getSpaceLoadBalanceConfig() {
      return this.spaceLoadBalanceConfig;
   }

   public void setSpaceLoadBalanceConfig(StorageDrsSpaceLoadBalanceConfig var1) {
      this.spaceLoadBalanceConfig = var1;
   }

   public StorageDrsIoLoadBalanceConfig getIoLoadBalanceConfig() {
      return this.ioLoadBalanceConfig;
   }

   public void setIoLoadBalanceConfig(StorageDrsIoLoadBalanceConfig var1) {
      this.ioLoadBalanceConfig = var1;
   }

   public StorageDrsAutomationConfig getAutomationOverrides() {
      return this.automationOverrides;
   }

   public void setAutomationOverrides(StorageDrsAutomationConfig var1) {
      this.automationOverrides = var1;
   }

   public List<ClusterRuleSpec> getRule() {
      if (this.rule == null) {
         this.rule = new ArrayList();
      }

      return this.rule;
   }

   public List<StorageDrsOptionSpec> getOption() {
      if (this.option == null) {
         this.option = new ArrayList();
      }

      return this.option;
   }
}
