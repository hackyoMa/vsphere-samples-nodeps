package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OpaqueNetworkTargetInfo",
   propOrder = {"network", "networkReservationSupported"}
)
public class OpaqueNetworkTargetInfo extends VirtualMachineTargetInfo {
   @XmlElement(
      required = true
   )
   protected OpaqueNetworkSummary network;
   protected Boolean networkReservationSupported;

   public OpaqueNetworkSummary getNetwork() {
      return this.network;
   }

   public void setNetwork(OpaqueNetworkSummary var1) {
      this.network = var1;
   }

   public Boolean isNetworkReservationSupported() {
      return this.networkReservationSupported;
   }

   public void setNetworkReservationSupported(Boolean var1) {
      this.networkReservationSupported = var1;
   }
}
