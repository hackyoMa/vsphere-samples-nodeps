package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDrsConfigInfo",
   propOrder = {"enabled", "enableVmBehaviorOverrides", "defaultVmBehavior", "vmotionRate", "option"}
)
public class ClusterDrsConfigInfo extends DynamicData {
   protected Boolean enabled;
   protected Boolean enableVmBehaviorOverrides;
   protected DrsBehavior defaultVmBehavior;
   protected Integer vmotionRate;
   protected List<OptionValue> option;

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public Boolean isEnableVmBehaviorOverrides() {
      return this.enableVmBehaviorOverrides;
   }

   public void setEnableVmBehaviorOverrides(Boolean var1) {
      this.enableVmBehaviorOverrides = var1;
   }

   public DrsBehavior getDefaultVmBehavior() {
      return this.defaultVmBehavior;
   }

   public void setDefaultVmBehavior(DrsBehavior var1) {
      this.defaultVmBehavior = var1;
   }

   public Integer getVmotionRate() {
      return this.vmotionRate;
   }

   public void setVmotionRate(Integer var1) {
      this.vmotionRate = var1;
   }

   public List<OptionValue> getOption() {
      if (this.option == null) {
         this.option = new ArrayList();
      }

      return this.option;
   }
}
