package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DistributedVirtualPortgroupInfo",
   propOrder = {"switchName", "switchUuid", "portgroupName", "portgroupKey", "portgroupType", "uplinkPortgroup", "portgroup", "networkReservationSupported"}
)
public class DistributedVirtualPortgroupInfo extends DynamicData {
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
   protected String portgroupName;
   @XmlElement(
      required = true
   )
   protected String portgroupKey;
   @XmlElement(
      required = true
   )
   protected String portgroupType;
   protected boolean uplinkPortgroup;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference portgroup;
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

   public String getPortgroupName() {
      return this.portgroupName;
   }

   public void setPortgroupName(String var1) {
      this.portgroupName = var1;
   }

   public String getPortgroupKey() {
      return this.portgroupKey;
   }

   public void setPortgroupKey(String var1) {
      this.portgroupKey = var1;
   }

   public String getPortgroupType() {
      return this.portgroupType;
   }

   public void setPortgroupType(String var1) {
      this.portgroupType = var1;
   }

   public boolean isUplinkPortgroup() {
      return this.uplinkPortgroup;
   }

   public void setUplinkPortgroup(boolean var1) {
      this.uplinkPortgroup = var1;
   }

   public ManagedObjectReference getPortgroup() {
      return this.portgroup;
   }

   public void setPortgroup(ManagedObjectReference var1) {
      this.portgroup = var1;
   }

   public Boolean isNetworkReservationSupported() {
      return this.networkReservationSupported;
   }

   public void setNetworkReservationSupported(Boolean var1) {
      this.networkReservationSupported = var1;
   }
}
