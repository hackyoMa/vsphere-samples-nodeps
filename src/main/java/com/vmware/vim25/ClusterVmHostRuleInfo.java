package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterVmHostRuleInfo",
   propOrder = {"vmGroupName", "affineHostGroupName", "antiAffineHostGroupName"}
)
public class ClusterVmHostRuleInfo extends ClusterRuleInfo {
   protected String vmGroupName;
   protected String affineHostGroupName;
   protected String antiAffineHostGroupName;

   public String getVmGroupName() {
      return this.vmGroupName;
   }

   public void setVmGroupName(String var1) {
      this.vmGroupName = var1;
   }

   public String getAffineHostGroupName() {
      return this.affineHostGroupName;
   }

   public void setAffineHostGroupName(String var1) {
      this.affineHostGroupName = var1;
   }

   public String getAntiAffineHostGroupName() {
      return this.antiAffineHostGroupName;
   }

   public void setAntiAffineHostGroupName(String var1) {
      this.antiAffineHostGroupName = var1;
   }
}
