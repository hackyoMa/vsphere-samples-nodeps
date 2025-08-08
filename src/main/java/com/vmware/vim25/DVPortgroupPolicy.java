package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVPortgroupPolicy",
   propOrder = {"blockOverrideAllowed", "shapingOverrideAllowed", "vendorConfigOverrideAllowed", "livePortMovingAllowed", "portConfigResetAtDisconnect", "networkResourcePoolOverrideAllowed", "trafficFilterOverrideAllowed"}
)
@XmlSeeAlso({VMwareDVSPortgroupPolicy.class})
public class DVPortgroupPolicy extends DynamicData {
   protected boolean blockOverrideAllowed;
   protected boolean shapingOverrideAllowed;
   protected boolean vendorConfigOverrideAllowed;
   protected boolean livePortMovingAllowed;
   protected boolean portConfigResetAtDisconnect;
   protected Boolean networkResourcePoolOverrideAllowed;
   protected Boolean trafficFilterOverrideAllowed;

   public boolean isBlockOverrideAllowed() {
      return this.blockOverrideAllowed;
   }

   public void setBlockOverrideAllowed(boolean var1) {
      this.blockOverrideAllowed = var1;
   }

   public boolean isShapingOverrideAllowed() {
      return this.shapingOverrideAllowed;
   }

   public void setShapingOverrideAllowed(boolean var1) {
      this.shapingOverrideAllowed = var1;
   }

   public boolean isVendorConfigOverrideAllowed() {
      return this.vendorConfigOverrideAllowed;
   }

   public void setVendorConfigOverrideAllowed(boolean var1) {
      this.vendorConfigOverrideAllowed = var1;
   }

   public boolean isLivePortMovingAllowed() {
      return this.livePortMovingAllowed;
   }

   public void setLivePortMovingAllowed(boolean var1) {
      this.livePortMovingAllowed = var1;
   }

   public boolean isPortConfigResetAtDisconnect() {
      return this.portConfigResetAtDisconnect;
   }

   public void setPortConfigResetAtDisconnect(boolean var1) {
      this.portConfigResetAtDisconnect = var1;
   }

   public Boolean isNetworkResourcePoolOverrideAllowed() {
      return this.networkResourcePoolOverrideAllowed;
   }

   public void setNetworkResourcePoolOverrideAllowed(Boolean var1) {
      this.networkResourcePoolOverrideAllowed = var1;
   }

   public Boolean isTrafficFilterOverrideAllowed() {
      return this.trafficFilterOverrideAllowed;
   }

   public void setTrafficFilterOverrideAllowed(Boolean var1) {
      this.trafficFilterOverrideAllowed = var1;
   }
}
