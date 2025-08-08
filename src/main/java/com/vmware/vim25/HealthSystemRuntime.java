package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HealthSystemRuntime",
   propOrder = {"systemHealthInfo", "hardwareStatusInfo"}
)
public class HealthSystemRuntime extends DynamicData {
   protected HostSystemHealthInfo systemHealthInfo;
   protected HostHardwareStatusInfo hardwareStatusInfo;

   public HostSystemHealthInfo getSystemHealthInfo() {
      return this.systemHealthInfo;
   }

   public void setSystemHealthInfo(HostSystemHealthInfo var1) {
      this.systemHealthInfo = var1;
   }

   public HostHardwareStatusInfo getHardwareStatusInfo() {
      return this.hardwareStatusInfo;
   }

   public void setHardwareStatusInfo(HostHardwareStatusInfo var1) {
      this.hardwareStatusInfo = var1;
   }
}
