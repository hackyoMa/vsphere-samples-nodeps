package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostRuntimeInfo",
   propOrder = {"connectionState", "powerState", "standbyMode", "inMaintenanceMode", "inQuarantineMode", "bootTime", "healthSystemRuntime", "dasHostState", "tpmPcrValues", "vsanRuntimeInfo", "networkRuntimeInfo", "vFlashResourceRuntimeInfo", "hostMaxVirtualDiskCapacity", "cryptoState", "cryptoKeyId"}
)
public class HostRuntimeInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected HostSystemConnectionState connectionState;
   @XmlElement(
      required = true
   )
   protected HostSystemPowerState powerState;
   protected String standbyMode;
   protected boolean inMaintenanceMode;
   protected Boolean inQuarantineMode;
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar bootTime;
   protected HealthSystemRuntime healthSystemRuntime;
   protected ClusterDasFdmHostState dasHostState;
   protected List<HostTpmDigestInfo> tpmPcrValues;
   protected VsanHostRuntimeInfo vsanRuntimeInfo;
   protected HostRuntimeInfoNetworkRuntimeInfo networkRuntimeInfo;
   protected HostVFlashManagerVFlashResourceRunTimeInfo vFlashResourceRuntimeInfo;
   protected Long hostMaxVirtualDiskCapacity;
   protected String cryptoState;
   protected CryptoKeyId cryptoKeyId;

   public HostSystemConnectionState getConnectionState() {
      return this.connectionState;
   }

   public void setConnectionState(HostSystemConnectionState var1) {
      this.connectionState = var1;
   }

   public HostSystemPowerState getPowerState() {
      return this.powerState;
   }

   public void setPowerState(HostSystemPowerState var1) {
      this.powerState = var1;
   }

   public String getStandbyMode() {
      return this.standbyMode;
   }

   public void setStandbyMode(String var1) {
      this.standbyMode = var1;
   }

   public boolean isInMaintenanceMode() {
      return this.inMaintenanceMode;
   }

   public void setInMaintenanceMode(boolean var1) {
      this.inMaintenanceMode = var1;
   }

   public Boolean isInQuarantineMode() {
      return this.inQuarantineMode;
   }

   public void setInQuarantineMode(Boolean var1) {
      this.inQuarantineMode = var1;
   }

   public XMLGregorianCalendar getBootTime() {
      return this.bootTime;
   }

   public void setBootTime(XMLGregorianCalendar var1) {
      this.bootTime = var1;
   }

   public HealthSystemRuntime getHealthSystemRuntime() {
      return this.healthSystemRuntime;
   }

   public void setHealthSystemRuntime(HealthSystemRuntime var1) {
      this.healthSystemRuntime = var1;
   }

   public ClusterDasFdmHostState getDasHostState() {
      return this.dasHostState;
   }

   public void setDasHostState(ClusterDasFdmHostState var1) {
      this.dasHostState = var1;
   }

   public List<HostTpmDigestInfo> getTpmPcrValues() {
      if (this.tpmPcrValues == null) {
         this.tpmPcrValues = new ArrayList();
      }

      return this.tpmPcrValues;
   }

   public VsanHostRuntimeInfo getVsanRuntimeInfo() {
      return this.vsanRuntimeInfo;
   }

   public void setVsanRuntimeInfo(VsanHostRuntimeInfo var1) {
      this.vsanRuntimeInfo = var1;
   }

   public HostRuntimeInfoNetworkRuntimeInfo getNetworkRuntimeInfo() {
      return this.networkRuntimeInfo;
   }

   public void setNetworkRuntimeInfo(HostRuntimeInfoNetworkRuntimeInfo var1) {
      this.networkRuntimeInfo = var1;
   }

   public HostVFlashManagerVFlashResourceRunTimeInfo getVFlashResourceRuntimeInfo() {
      return this.vFlashResourceRuntimeInfo;
   }

   public void setVFlashResourceRuntimeInfo(HostVFlashManagerVFlashResourceRunTimeInfo var1) {
      this.vFlashResourceRuntimeInfo = var1;
   }

   public Long getHostMaxVirtualDiskCapacity() {
      return this.hostMaxVirtualDiskCapacity;
   }

   public void setHostMaxVirtualDiskCapacity(Long var1) {
      this.hostMaxVirtualDiskCapacity = var1;
   }

   public String getCryptoState() {
      return this.cryptoState;
   }

   public void setCryptoState(String var1) {
      this.cryptoState = var1;
   }

   public CryptoKeyId getCryptoKeyId() {
      return this.cryptoKeyId;
   }

   public void setCryptoKeyId(CryptoKeyId var1) {
      this.cryptoKeyId = var1;
   }
}
