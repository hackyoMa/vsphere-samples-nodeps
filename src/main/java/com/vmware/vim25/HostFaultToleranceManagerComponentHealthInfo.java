package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostFaultToleranceManagerComponentHealthInfo",
   propOrder = {"isStorageHealthy", "isNetworkHealthy"}
)
public class HostFaultToleranceManagerComponentHealthInfo extends DynamicData {
   protected boolean isStorageHealthy;
   protected boolean isNetworkHealthy;

   public boolean isIsStorageHealthy() {
      return this.isStorageHealthy;
   }

   public void setIsStorageHealthy(boolean var1) {
      this.isStorageHealthy = var1;
   }

   public boolean isIsNetworkHealthy() {
      return this.isNetworkHealthy;
   }

   public void setIsNetworkHealthy(boolean var1) {
      this.isNetworkHealthy = var1;
   }
}
