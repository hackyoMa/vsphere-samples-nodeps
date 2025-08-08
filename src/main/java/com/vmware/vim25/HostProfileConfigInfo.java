package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostProfileConfigInfo",
   propOrder = {"applyProfile", "defaultComplyProfile", "defaultComplyLocator", "customComplyProfile", "disabledExpressionList", "description"}
)
public class HostProfileConfigInfo extends ProfileConfigInfo {
   protected HostApplyProfile applyProfile;
   protected ComplianceProfile defaultComplyProfile;
   protected List<ComplianceLocator> defaultComplyLocator;
   protected ComplianceProfile customComplyProfile;
   protected List<String> disabledExpressionList;
   protected ProfileDescription description;

   public HostApplyProfile getApplyProfile() {
      return this.applyProfile;
   }

   public void setApplyProfile(HostApplyProfile var1) {
      this.applyProfile = var1;
   }

   public ComplianceProfile getDefaultComplyProfile() {
      return this.defaultComplyProfile;
   }

   public void setDefaultComplyProfile(ComplianceProfile var1) {
      this.defaultComplyProfile = var1;
   }

   public List<ComplianceLocator> getDefaultComplyLocator() {
      if (this.defaultComplyLocator == null) {
         this.defaultComplyLocator = new ArrayList();
      }

      return this.defaultComplyLocator;
   }

   public ComplianceProfile getCustomComplyProfile() {
      return this.customComplyProfile;
   }

   public void setCustomComplyProfile(ComplianceProfile var1) {
      this.customComplyProfile = var1;
   }

   public List<String> getDisabledExpressionList() {
      if (this.disabledExpressionList == null) {
         this.disabledExpressionList = new ArrayList();
      }

      return this.disabledExpressionList;
   }

   public ProfileDescription getDescription() {
      return this.description;
   }

   public void setDescription(ProfileDescription var1) {
      this.description = var1;
   }
}
