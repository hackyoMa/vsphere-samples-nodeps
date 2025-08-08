package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostInternetScsiHbaDiscoveryCapabilities",
   propOrder = {"iSnsDiscoverySettable", "slpDiscoverySettable", "staticTargetDiscoverySettable", "sendTargetsDiscoverySettable"}
)
public class HostInternetScsiHbaDiscoveryCapabilities extends DynamicData {
   protected boolean iSnsDiscoverySettable;
   protected boolean slpDiscoverySettable;
   protected boolean staticTargetDiscoverySettable;
   protected boolean sendTargetsDiscoverySettable;

   public boolean isISnsDiscoverySettable() {
      return this.iSnsDiscoverySettable;
   }

   public void setISnsDiscoverySettable(boolean var1) {
      this.iSnsDiscoverySettable = var1;
   }

   public boolean isSlpDiscoverySettable() {
      return this.slpDiscoverySettable;
   }

   public void setSlpDiscoverySettable(boolean var1) {
      this.slpDiscoverySettable = var1;
   }

   public boolean isStaticTargetDiscoverySettable() {
      return this.staticTargetDiscoverySettable;
   }

   public void setStaticTargetDiscoverySettable(boolean var1) {
      this.staticTargetDiscoverySettable = var1;
   }

   public boolean isSendTargetsDiscoverySettable() {
      return this.sendTargetsDiscoverySettable;
   }

   public void setSendTargetsDiscoverySettable(boolean var1) {
      this.sendTargetsDiscoverySettable = var1;
   }
}
