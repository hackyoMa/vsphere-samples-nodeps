package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDasVmConfigInfo",
   propOrder = {"key", "restartPriority", "powerOffOnIsolation", "dasSettings"}
)
public class ClusterDasVmConfigInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference key;
   protected DasVmPriority restartPriority;
   protected Boolean powerOffOnIsolation;
   protected ClusterDasVmSettings dasSettings;

   public ManagedObjectReference getKey() {
      return this.key;
   }

   public void setKey(ManagedObjectReference var1) {
      this.key = var1;
   }

   public DasVmPriority getRestartPriority() {
      return this.restartPriority;
   }

   public void setRestartPriority(DasVmPriority var1) {
      this.restartPriority = var1;
   }

   public Boolean isPowerOffOnIsolation() {
      return this.powerOffOnIsolation;
   }

   public void setPowerOffOnIsolation(Boolean var1) {
      this.powerOffOnIsolation = var1;
   }

   public ClusterDasVmSettings getDasSettings() {
      return this.dasSettings;
   }

   public void setDasSettings(ClusterDasVmSettings var1) {
      this.dasSettings = var1;
   }
}
