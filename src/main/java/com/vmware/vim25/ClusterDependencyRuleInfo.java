package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDependencyRuleInfo",
   propOrder = {"vmGroup", "dependsOnVmGroup"}
)
public class ClusterDependencyRuleInfo extends ClusterRuleInfo {
   @XmlElement(
      required = true
   )
   protected String vmGroup;
   @XmlElement(
      required = true
   )
   protected String dependsOnVmGroup;

   public String getVmGroup() {
      return this.vmGroup;
   }

   public void setVmGroup(String var1) {
      this.vmGroup = var1;
   }

   public String getDependsOnVmGroup() {
      return this.dependsOnVmGroup;
   }

   public void setDependsOnVmGroup(String var1) {
      this.dependsOnVmGroup = var1;
   }
}
