package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDatastoreSystemCapabilities",
   propOrder = {"nfsMountCreationRequired", "nfsMountCreationSupported", "localDatastoreSupported", "vmfsExtentExpansionSupported"}
)
public class HostDatastoreSystemCapabilities extends DynamicData {
   protected boolean nfsMountCreationRequired;
   protected boolean nfsMountCreationSupported;
   protected boolean localDatastoreSupported;
   protected Boolean vmfsExtentExpansionSupported;

   public boolean isNfsMountCreationRequired() {
      return this.nfsMountCreationRequired;
   }

   public void setNfsMountCreationRequired(boolean var1) {
      this.nfsMountCreationRequired = var1;
   }

   public boolean isNfsMountCreationSupported() {
      return this.nfsMountCreationSupported;
   }

   public void setNfsMountCreationSupported(boolean var1) {
      this.nfsMountCreationSupported = var1;
   }

   public boolean isLocalDatastoreSupported() {
      return this.localDatastoreSupported;
   }

   public void setLocalDatastoreSupported(boolean var1) {
      this.localDatastoreSupported = var1;
   }

   public Boolean isVmfsExtentExpansionSupported() {
      return this.vmfsExtentExpansionSupported;
   }

   public void setVmfsExtentExpansionSupported(Boolean var1) {
      this.vmfsExtentExpansionSupported = var1;
   }
}
