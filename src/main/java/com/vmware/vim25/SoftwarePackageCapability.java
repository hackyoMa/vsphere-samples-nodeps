package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SoftwarePackageCapability",
   propOrder = {"liveInstallAllowed", "liveRemoveAllowed", "statelessReady", "overlay"}
)
public class SoftwarePackageCapability extends DynamicData {
   protected Boolean liveInstallAllowed;
   protected Boolean liveRemoveAllowed;
   protected Boolean statelessReady;
   protected Boolean overlay;

   public Boolean isLiveInstallAllowed() {
      return this.liveInstallAllowed;
   }

   public void setLiveInstallAllowed(Boolean var1) {
      this.liveInstallAllowed = var1;
   }

   public Boolean isLiveRemoveAllowed() {
      return this.liveRemoveAllowed;
   }

   public void setLiveRemoveAllowed(Boolean var1) {
      this.liveRemoveAllowed = var1;
   }

   public Boolean isStatelessReady() {
      return this.statelessReady;
   }

   public void setStatelessReady(Boolean var1) {
      this.statelessReady = var1;
   }

   public Boolean isOverlay() {
      return this.overlay;
   }

   public void setOverlay(Boolean var1) {
      this.overlay = var1;
   }
}
