package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostProfileCompleteConfigSpec",
   propOrder = {"applyProfile", "customComplyProfile", "disabledExpressionListChanged", "disabledExpressionList", "validatorHost", "validating", "hostConfig"}
)
public class HostProfileCompleteConfigSpec extends HostProfileConfigSpec {
   protected HostApplyProfile applyProfile;
   protected ComplianceProfile customComplyProfile;
   protected boolean disabledExpressionListChanged;
   protected List<String> disabledExpressionList;
   protected ManagedObjectReference validatorHost;
   protected Boolean validating;
   protected HostProfileConfigInfo hostConfig;

   public HostApplyProfile getApplyProfile() {
      return this.applyProfile;
   }

   public void setApplyProfile(HostApplyProfile var1) {
      this.applyProfile = var1;
   }

   public ComplianceProfile getCustomComplyProfile() {
      return this.customComplyProfile;
   }

   public void setCustomComplyProfile(ComplianceProfile var1) {
      this.customComplyProfile = var1;
   }

   public boolean isDisabledExpressionListChanged() {
      return this.disabledExpressionListChanged;
   }

   public void setDisabledExpressionListChanged(boolean var1) {
      this.disabledExpressionListChanged = var1;
   }

   public List<String> getDisabledExpressionList() {
      if (this.disabledExpressionList == null) {
         this.disabledExpressionList = new ArrayList();
      }

      return this.disabledExpressionList;
   }

   public ManagedObjectReference getValidatorHost() {
      return this.validatorHost;
   }

   public void setValidatorHost(ManagedObjectReference var1) {
      this.validatorHost = var1;
   }

   public Boolean isValidating() {
      return this.validating;
   }

   public void setValidating(Boolean var1) {
      this.validating = var1;
   }

   public HostProfileConfigInfo getHostConfig() {
      return this.hostConfig;
   }

   public void setHostConfig(HostProfileConfigInfo var1) {
      this.hostConfig = var1;
   }
}
