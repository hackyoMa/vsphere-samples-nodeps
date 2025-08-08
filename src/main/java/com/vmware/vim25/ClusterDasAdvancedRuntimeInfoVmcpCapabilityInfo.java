package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterDasAdvancedRuntimeInfoVmcpCapabilityInfo",
   propOrder = {"storageAPDSupported", "storagePDLSupported"}
)
public class ClusterDasAdvancedRuntimeInfoVmcpCapabilityInfo extends DynamicData {
   protected boolean storageAPDSupported;
   protected boolean storagePDLSupported;

   public boolean isStorageAPDSupported() {
      return this.storageAPDSupported;
   }

   public void setStorageAPDSupported(boolean var1) {
      this.storageAPDSupported = var1;
   }

   public boolean isStoragePDLSupported() {
      return this.storagePDLSupported;
   }

   public void setStoragePDLSupported(boolean var1) {
      this.storagePDLSupported = var1;
   }
}
