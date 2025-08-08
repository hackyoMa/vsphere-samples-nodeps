package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualEthernetCardNetworkBackingInfo",
   propOrder = {"network", "inPassthroughMode"}
)
public class VirtualEthernetCardNetworkBackingInfo extends VirtualDeviceDeviceBackingInfo {
   protected ManagedObjectReference network;
   protected Boolean inPassthroughMode;

   public ManagedObjectReference getNetwork() {
      return this.network;
   }

   public void setNetwork(ManagedObjectReference var1) {
      this.network = var1;
   }

   public Boolean isInPassthroughMode() {
      return this.inPassthroughMode;
   }

   public void setInPassthroughMode(Boolean var1) {
      this.inPassthroughMode = var1;
   }
}
