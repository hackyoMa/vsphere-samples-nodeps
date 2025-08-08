package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ClusterNetworkConfigSpec",
   propOrder = {"networkPortGroup", "ipSettings"}
)
public class ClusterNetworkConfigSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference networkPortGroup;
   @XmlElement(
      required = true
   )
   protected CustomizationIPSettings ipSettings;

   public ManagedObjectReference getNetworkPortGroup() {
      return this.networkPortGroup;
   }

   public void setNetworkPortGroup(ManagedObjectReference var1) {
      this.networkPortGroup = var1;
   }

   public CustomizationIPSettings getIpSettings() {
      return this.ipSettings;
   }

   public void setIpSettings(CustomizationIPSettings var1) {
      this.ipSettings = var1;
   }
}
