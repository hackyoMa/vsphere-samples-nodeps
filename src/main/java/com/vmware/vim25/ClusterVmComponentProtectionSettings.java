package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterVmComponentProtectionSettings",
   propOrder = {"vmStorageProtectionForAPD", "enableAPDTimeoutForHosts", "vmTerminateDelayForAPDSec", "vmReactionOnAPDCleared", "vmStorageProtectionForPDL"}
)
public class ClusterVmComponentProtectionSettings extends DynamicData {
   protected String vmStorageProtectionForAPD;
   protected Boolean enableAPDTimeoutForHosts;
   protected Integer vmTerminateDelayForAPDSec;
   protected String vmReactionOnAPDCleared;
   protected String vmStorageProtectionForPDL;

   public String getVmStorageProtectionForAPD() {
      return this.vmStorageProtectionForAPD;
   }

   public void setVmStorageProtectionForAPD(String var1) {
      this.vmStorageProtectionForAPD = var1;
   }

   public Boolean isEnableAPDTimeoutForHosts() {
      return this.enableAPDTimeoutForHosts;
   }

   public void setEnableAPDTimeoutForHosts(Boolean var1) {
      this.enableAPDTimeoutForHosts = var1;
   }

   public Integer getVmTerminateDelayForAPDSec() {
      return this.vmTerminateDelayForAPDSec;
   }

   public void setVmTerminateDelayForAPDSec(Integer var1) {
      this.vmTerminateDelayForAPDSec = var1;
   }

   public String getVmReactionOnAPDCleared() {
      return this.vmReactionOnAPDCleared;
   }

   public void setVmReactionOnAPDCleared(String var1) {
      this.vmReactionOnAPDCleared = var1;
   }

   public String getVmStorageProtectionForPDL() {
      return this.vmStorageProtectionForPDL;
   }

   public void setVmStorageProtectionForPDL(String var1) {
      this.vmStorageProtectionForPDL = var1;
   }
}
