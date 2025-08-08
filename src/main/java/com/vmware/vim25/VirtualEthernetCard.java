package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualEthernetCard",
   propOrder = {"addressType", "macAddress", "wakeOnLanEnabled", "resourceAllocation", "externalId", "uptCompatibilityEnabled"}
)
@XmlSeeAlso({VirtualSriovEthernetCard.class, VirtualPCNet32.class, VirtualE1000E.class, VirtualE1000.class, VirtualVmxnet.class})
public class VirtualEthernetCard extends VirtualDevice {
   protected String addressType;
   protected String macAddress;
   protected Boolean wakeOnLanEnabled;
   protected VirtualEthernetCardResourceAllocation resourceAllocation;
   protected String externalId;
   protected Boolean uptCompatibilityEnabled;

   public String getAddressType() {
      return this.addressType;
   }

   public void setAddressType(String var1) {
      this.addressType = var1;
   }

   public String getMacAddress() {
      return this.macAddress;
   }

   public void setMacAddress(String var1) {
      this.macAddress = var1;
   }

   public Boolean isWakeOnLanEnabled() {
      return this.wakeOnLanEnabled;
   }

   public void setWakeOnLanEnabled(Boolean var1) {
      this.wakeOnLanEnabled = var1;
   }

   public VirtualEthernetCardResourceAllocation getResourceAllocation() {
      return this.resourceAllocation;
   }

   public void setResourceAllocation(VirtualEthernetCardResourceAllocation var1) {
      this.resourceAllocation = var1;
   }

   public String getExternalId() {
      return this.externalId;
   }

   public void setExternalId(String var1) {
      this.externalId = var1;
   }

   public Boolean isUptCompatibilityEnabled() {
      return this.uptCompatibilityEnabled;
   }

   public void setUptCompatibilityEnabled(Boolean var1) {
      this.uptCompatibilityEnabled = var1;
   }
}
