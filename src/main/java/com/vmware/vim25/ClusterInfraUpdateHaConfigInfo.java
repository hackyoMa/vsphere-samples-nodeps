package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterInfraUpdateHaConfigInfo",
   propOrder = {"enabled", "behavior", "moderateRemediation", "severeRemediation", "providers"}
)
public class ClusterInfraUpdateHaConfigInfo extends DynamicData {
   protected Boolean enabled;
   protected String behavior;
   protected String moderateRemediation;
   protected String severeRemediation;
   protected List<String> providers;

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public String getBehavior() {
      return this.behavior;
   }

   public void setBehavior(String var1) {
      this.behavior = var1;
   }

   public String getModerateRemediation() {
      return this.moderateRemediation;
   }

   public void setModerateRemediation(String var1) {
      this.moderateRemediation = var1;
   }

   public String getSevereRemediation() {
      return this.severeRemediation;
   }

   public void setSevereRemediation(String var1) {
      this.severeRemediation = var1;
   }

   public List<String> getProviders() {
      if (this.providers == null) {
         this.providers = new ArrayList();
      }

      return this.providers;
   }
}
