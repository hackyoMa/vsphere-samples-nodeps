package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "IpPoolAssociation",
   propOrder = {"network", "networkName"}
)
public class IpPoolAssociation extends DynamicData {
   protected ManagedObjectReference network;
   @XmlElement(
      required = true
   )
   protected String networkName;

   public ManagedObjectReference getNetwork() {
      return this.network;
   }

   public void setNetwork(ManagedObjectReference var1) {
      this.network = var1;
   }

   public String getNetworkName() {
      return this.networkName;
   }

   public void setNetworkName(String var1) {
      this.networkName = var1;
   }
}
