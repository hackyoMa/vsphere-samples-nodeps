package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostPatchManagerStatus",
   propOrder = {"id", "applicable", "reason", "integrity", "installed", "installState", "prerequisitePatch", "restartRequired", "reconnectRequired", "vmOffRequired", "supersededPatchIds"}
)
public class HostPatchManagerStatus extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String id;
   protected boolean applicable;
   protected List<String> reason;
   protected String integrity;
   protected boolean installed;
   protected List<String> installState;
   protected List<HostPatchManagerStatusPrerequisitePatch> prerequisitePatch;
   protected boolean restartRequired;
   protected boolean reconnectRequired;
   protected boolean vmOffRequired;
   protected List<String> supersededPatchIds;

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public boolean isApplicable() {
      return this.applicable;
   }

   public void setApplicable(boolean var1) {
      this.applicable = var1;
   }

   public List<String> getReason() {
      if (this.reason == null) {
         this.reason = new ArrayList();
      }

      return this.reason;
   }

   public String getIntegrity() {
      return this.integrity;
   }

   public void setIntegrity(String var1) {
      this.integrity = var1;
   }

   public boolean isInstalled() {
      return this.installed;
   }

   public void setInstalled(boolean var1) {
      this.installed = var1;
   }

   public List<String> getInstallState() {
      if (this.installState == null) {
         this.installState = new ArrayList();
      }

      return this.installState;
   }

   public List<HostPatchManagerStatusPrerequisitePatch> getPrerequisitePatch() {
      if (this.prerequisitePatch == null) {
         this.prerequisitePatch = new ArrayList();
      }

      return this.prerequisitePatch;
   }

   public boolean isRestartRequired() {
      return this.restartRequired;
   }

   public void setRestartRequired(boolean var1) {
      this.restartRequired = var1;
   }

   public boolean isReconnectRequired() {
      return this.reconnectRequired;
   }

   public void setReconnectRequired(boolean var1) {
      this.reconnectRequired = var1;
   }

   public boolean isVmOffRequired() {
      return this.vmOffRequired;
   }

   public void setVmOffRequired(boolean var1) {
      this.vmOffRequired = var1;
   }

   public List<String> getSupersededPatchIds() {
      if (this.supersededPatchIds == null) {
         this.supersededPatchIds = new ArrayList();
      }

      return this.supersededPatchIds;
   }
}
