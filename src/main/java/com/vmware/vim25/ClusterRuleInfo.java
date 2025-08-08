package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterRuleInfo",
   propOrder = {"key", "status", "enabled", "name", "mandatory", "userCreated", "inCompliance", "ruleUuid"}
)
@XmlSeeAlso({ClusterDependencyRuleInfo.class, ClusterAffinityRuleSpec.class, ClusterAntiAffinityRuleSpec.class, VirtualDiskRuleSpec.class, VirtualDiskAntiAffinityRuleSpec.class, ClusterVmHostRuleInfo.class})
public class ClusterRuleInfo extends DynamicData {
   protected Integer key;
   protected ManagedEntityStatus status;
   protected Boolean enabled;
   protected String name;
   protected Boolean mandatory;
   protected Boolean userCreated;
   protected Boolean inCompliance;
   protected String ruleUuid;

   public Integer getKey() {
      return this.key;
   }

   public void setKey(Integer var1) {
      this.key = var1;
   }

   public ManagedEntityStatus getStatus() {
      return this.status;
   }

   public void setStatus(ManagedEntityStatus var1) {
      this.status = var1;
   }

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public Boolean isMandatory() {
      return this.mandatory;
   }

   public void setMandatory(Boolean var1) {
      this.mandatory = var1;
   }

   public Boolean isUserCreated() {
      return this.userCreated;
   }

   public void setUserCreated(Boolean var1) {
      this.userCreated = var1;
   }

   public Boolean isInCompliance() {
      return this.inCompliance;
   }

   public void setInCompliance(Boolean var1) {
      this.inCompliance = var1;
   }

   public String getRuleUuid() {
      return this.ruleUuid;
   }

   public void setRuleUuid(String var1) {
      this.ruleUuid = var1;
   }
}
