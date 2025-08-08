package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PhysicalNicCdpDeviceCapability",
   propOrder = {"router", "transparentBridge", "sourceRouteBridge", "networkSwitch", "host", "igmpEnabled", "repeater"}
)
public class PhysicalNicCdpDeviceCapability extends DynamicData {
   protected boolean router;
   protected boolean transparentBridge;
   protected boolean sourceRouteBridge;
   protected boolean networkSwitch;
   protected boolean host;
   protected boolean igmpEnabled;
   protected boolean repeater;

   public boolean isRouter() {
      return this.router;
   }

   public void setRouter(boolean var1) {
      this.router = var1;
   }

   public boolean isTransparentBridge() {
      return this.transparentBridge;
   }

   public void setTransparentBridge(boolean var1) {
      this.transparentBridge = var1;
   }

   public boolean isSourceRouteBridge() {
      return this.sourceRouteBridge;
   }

   public void setSourceRouteBridge(boolean var1) {
      this.sourceRouteBridge = var1;
   }

   public boolean isNetworkSwitch() {
      return this.networkSwitch;
   }

   public void setNetworkSwitch(boolean var1) {
      this.networkSwitch = var1;
   }

   public boolean isHost() {
      return this.host;
   }

   public void setHost(boolean var1) {
      this.host = var1;
   }

   public boolean isIgmpEnabled() {
      return this.igmpEnabled;
   }

   public void setIgmpEnabled(boolean var1) {
      this.igmpEnabled = var1;
   }

   public boolean isRepeater() {
      return this.repeater;
   }

   public void setRepeater(boolean var1) {
      this.repeater = var1;
   }
}
