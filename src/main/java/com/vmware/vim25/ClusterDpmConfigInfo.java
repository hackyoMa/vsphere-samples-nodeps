package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDpmConfigInfo",
   propOrder = {"enabled", "defaultDpmBehavior", "hostPowerActionRate", "option"}
)
public class ClusterDpmConfigInfo extends DynamicData {
   protected Boolean enabled;
   protected DpmBehavior defaultDpmBehavior;
   protected Integer hostPowerActionRate;
   protected List<OptionValue> option;

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public DpmBehavior getDefaultDpmBehavior() {
      return this.defaultDpmBehavior;
   }

   public void setDefaultDpmBehavior(DpmBehavior var1) {
      this.defaultDpmBehavior = var1;
   }

   public Integer getHostPowerActionRate() {
      return this.hostPowerActionRate;
   }

   public void setHostPowerActionRate(Integer var1) {
      this.hostPowerActionRate = var1;
   }

   public List<OptionValue> getOption() {
      if (this.option == null) {
         this.option = new ArrayList();
      }

      return this.option;
   }
}
