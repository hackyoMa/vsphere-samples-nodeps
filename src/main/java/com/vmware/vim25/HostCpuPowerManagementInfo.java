package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostCpuPowerManagementInfo",
   propOrder = {"currentPolicy", "hardwareSupport"}
)
public class HostCpuPowerManagementInfo extends DynamicData {
   protected String currentPolicy;
   protected String hardwareSupport;

   public String getCurrentPolicy() {
      return this.currentPolicy;
   }

   public void setCurrentPolicy(String var1) {
      this.currentPolicy = var1;
   }

   public String getHardwareSupport() {
      return this.hardwareSupport;
   }

   public void setHardwareSupport(String var1) {
      this.hardwareSupport = var1;
   }
}
