package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmPodConfigForPlacement",
   propOrder = {"storagePod", "disk", "vmConfig", "interVmRule"}
)
public class VmPodConfigForPlacement extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference storagePod;
   protected List<PodDiskLocator> disk;
   protected StorageDrsVmConfigInfo vmConfig;
   protected List<ClusterRuleInfo> interVmRule;

   public ManagedObjectReference getStoragePod() {
      return this.storagePod;
   }

   public void setStoragePod(ManagedObjectReference var1) {
      this.storagePod = var1;
   }

   public List<PodDiskLocator> getDisk() {
      if (this.disk == null) {
         this.disk = new ArrayList();
      }

      return this.disk;
   }

   public StorageDrsVmConfigInfo getVmConfig() {
      return this.vmConfig;
   }

   public void setVmConfig(StorageDrsVmConfigInfo var1) {
      this.vmConfig = var1;
   }

   public List<ClusterRuleInfo> getInterVmRule() {
      if (this.interVmRule == null) {
         this.interVmRule = new ArrayList();
      }

      return this.interVmRule;
   }
}
