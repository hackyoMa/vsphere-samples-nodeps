package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "IscsiPortInfo",
   propOrder = {"vnicDevice", "vnic", "pnicDevice", "pnic", "switchName", "switchUuid", "portgroupName", "portgroupKey", "portKey", "opaqueNetworkId", "opaqueNetworkType", "opaqueNetworkName", "externalId", "complianceStatus", "pathStatus"}
)
public class IscsiPortInfo extends DynamicData {
   protected String vnicDevice;
   protected HostVirtualNic vnic;
   protected String pnicDevice;
   protected PhysicalNic pnic;
   protected String switchName;
   protected String switchUuid;
   protected String portgroupName;
   protected String portgroupKey;
   protected String portKey;
   protected String opaqueNetworkId;
   protected String opaqueNetworkType;
   protected String opaqueNetworkName;
   protected String externalId;
   protected IscsiStatus complianceStatus;
   protected String pathStatus;

   public String getVnicDevice() {
      return this.vnicDevice;
   }

   public void setVnicDevice(String var1) {
      this.vnicDevice = var1;
   }

   public HostVirtualNic getVnic() {
      return this.vnic;
   }

   public void setVnic(HostVirtualNic var1) {
      this.vnic = var1;
   }

   public String getPnicDevice() {
      return this.pnicDevice;
   }

   public void setPnicDevice(String var1) {
      this.pnicDevice = var1;
   }

   public PhysicalNic getPnic() {
      return this.pnic;
   }

   public void setPnic(PhysicalNic var1) {
      this.pnic = var1;
   }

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

   public String getPortKey() {
      return this.portKey;
   }

   public void setPortKey(String var1) {
      this.portKey = var1;
   }

   public String getOpaqueNetworkId() {
      return this.opaqueNetworkId;
   }

   public void setOpaqueNetworkId(String var1) {
      this.opaqueNetworkId = var1;
   }

   public String getOpaqueNetworkType() {
      return this.opaqueNetworkType;
   }

   public void setOpaqueNetworkType(String var1) {
      this.opaqueNetworkType = var1;
   }

   public String getOpaqueNetworkName() {
      return this.opaqueNetworkName;
   }

   public void setOpaqueNetworkName(String var1) {
      this.opaqueNetworkName = var1;
   }

   public String getExternalId() {
      return this.externalId;
   }

   public void setExternalId(String var1) {
      this.externalId = var1;
   }

   public IscsiStatus getComplianceStatus() {
      return this.complianceStatus;
   }

   public void setComplianceStatus(IscsiStatus var1) {
      this.complianceStatus = var1;
   }

   public String getPathStatus() {
      return this.pathStatus;
   }

   public void setPathStatus(String var1) {
      this.pathStatus = var1;
   }
}
