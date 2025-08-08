package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualSwitchInfo",
   propOrder = {"switchName", "switchUuid", "distributedVirtualSwitch", "networkReservationSupported"}
)
public class DistributedVirtualSwitchInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String switchName;
   @XmlElement(
      required = true
   )
   protected String switchUuid;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference distributedVirtualSwitch;
   protected Boolean networkReservationSupported;

   public String getSwitchName() {
      return this.switchName;
   }

   public void setSwitchName(String var1) {
      this.switchName = var1;
   }

   public String getSwitchUuid() {
      return this.switchUuid;
   }

   public void setSwitchUuid(String var1) {
      this.switchUuid = var1;
   }

   public ManagedObjectReference getDistributedVirtualSwitch() {
      return this.distributedVirtualSwitch;
   }

   public void setDistributedVirtualSwitch(ManagedObjectReference var1) {
      this.distributedVirtualSwitch = var1;
   }

   public Boolean isNetworkReservationSupported() {
      return this.networkReservationSupported;
   }

   public void setNetworkReservationSupported(Boolean var1) {
      this.networkReservationSupported = var1;
   }
}
