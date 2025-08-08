package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanHostConfigInfo",
   propOrder = {"enabled", "hostSystem", "clusterInfo", "storageInfo", "networkInfo", "faultDomainInfo"}
)
public class VsanHostConfigInfo extends DynamicData {
   protected Boolean enabled;
   protected ManagedObjectReference hostSystem;
   protected VsanHostConfigInfoClusterInfo clusterInfo;
   protected VsanHostConfigInfoStorageInfo storageInfo;
   protected VsanHostConfigInfoNetworkInfo networkInfo;
   protected VsanHostFaultDomainInfo faultDomainInfo;

   public Boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(Boolean var1) {
      this.enabled = var1;
   }

   public ManagedObjectReference getHostSystem() {
      return this.hostSystem;
   }

   public void setHostSystem(ManagedObjectReference var1) {
      this.hostSystem = var1;
   }

   public VsanHostConfigInfoClusterInfo getClusterInfo() {
      return this.clusterInfo;
   }

   public void setClusterInfo(VsanHostConfigInfoClusterInfo var1) {
      this.clusterInfo = var1;
   }

   public VsanHostConfigInfoStorageInfo getStorageInfo() {
      return this.storageInfo;
   }

   public void setStorageInfo(VsanHostConfigInfoStorageInfo var1) {
      this.storageInfo = var1;
   }

   public VsanHostConfigInfoNetworkInfo getNetworkInfo() {
      return this.networkInfo;
   }

   public void setNetworkInfo(VsanHostConfigInfoNetworkInfo var1) {
      this.networkInfo = var1;
   }

   public VsanHostFaultDomainInfo getFaultDomainInfo() {
      return this.faultDomainInfo;
   }

   public void setFaultDomainInfo(VsanHostFaultDomainInfo var1) {
      this.faultDomainInfo = var1;
   }
}
