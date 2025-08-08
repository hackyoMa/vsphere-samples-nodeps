package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "Capability",
   propOrder = {"provisioningSupported", "multiHostSupported", "userShellAccessSupported", "supportedEVCMode", "networkBackupAndRestoreSupported", "ftDrsWithoutEvcSupported"}
)
public class Capability extends DynamicData {
   protected boolean provisioningSupported;
   protected boolean multiHostSupported;
   protected boolean userShellAccessSupported;
   protected List<EVCMode> supportedEVCMode;
   protected Boolean networkBackupAndRestoreSupported;
   protected Boolean ftDrsWithoutEvcSupported;

   public boolean isProvisioningSupported() {
      return this.provisioningSupported;
   }

   public void setProvisioningSupported(boolean var1) {
      this.provisioningSupported = var1;
   }

   public boolean isMultiHostSupported() {
      return this.multiHostSupported;
   }

   public void setMultiHostSupported(boolean var1) {
      this.multiHostSupported = var1;
   }

   public boolean isUserShellAccessSupported() {
      return this.userShellAccessSupported;
   }

   public void setUserShellAccessSupported(boolean var1) {
      this.userShellAccessSupported = var1;
   }

   public List<EVCMode> getSupportedEVCMode() {
      if (this.supportedEVCMode == null) {
         this.supportedEVCMode = new ArrayList();
      }

      return this.supportedEVCMode;
   }

   public Boolean isNetworkBackupAndRestoreSupported() {
      return this.networkBackupAndRestoreSupported;
   }

   public void setNetworkBackupAndRestoreSupported(Boolean var1) {
      this.networkBackupAndRestoreSupported = var1;
   }

   public Boolean isFtDrsWithoutEvcSupported() {
      return this.ftDrsWithoutEvcSupported;
   }

   public void setFtDrsWithoutEvcSupported(Boolean var1) {
      this.ftDrsWithoutEvcSupported = var1;
   }
}
