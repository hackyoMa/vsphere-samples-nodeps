package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSConfigInfo",
   propOrder = {"uuid", "name", "numStandalonePorts", "numPorts", "maxPorts", "uplinkPortPolicy", "uplinkPortgroup", "defaultPortConfig", "host", "productInfo", "targetInfo", "extensionKey", "vendorSpecificConfig", "policy", "description", "configVersion", "contact", "switchIpAddress", "createTime", "networkResourceManagementEnabled", "defaultProxySwitchMaxNumPorts", "healthCheckConfig", "infrastructureTrafficResourceConfig", "netResourcePoolTrafficResourceConfig", "networkResourceControlVersion", "vmVnicNetworkResourcePool", "pnicCapacityRatioForReservation"}
)
@XmlSeeAlso({VMwareDVSConfigInfo.class})
public class DVSConfigInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String uuid;
   @XmlElement(
      required = true
   )
   protected String name;
   protected int numStandalonePorts;
   protected int numPorts;
   protected int maxPorts;
   @XmlElement(
      required = true
   )
   protected DVSUplinkPortPolicy uplinkPortPolicy;
   protected List<ManagedObjectReference> uplinkPortgroup;
   @XmlElement(
      required = true
   )
   protected DVPortSetting defaultPortConfig;
   protected List<DistributedVirtualSwitchHostMember> host;
   @XmlElement(
      required = true
   )
   protected DistributedVirtualSwitchProductSpec productInfo;
   protected DistributedVirtualSwitchProductSpec targetInfo;
   protected String extensionKey;
   protected List<DistributedVirtualSwitchKeyedOpaqueBlob> vendorSpecificConfig;
   protected DVSPolicy policy;
   protected String description;
   @XmlElement(
      required = true
   )
   protected String configVersion;
   @XmlElement(
      required = true
   )
   protected DVSContactInfo contact;
   protected String switchIpAddress;
   @XmlElement(
      required = true
   )
   @XmlSchemaType(
      name = "dateTime"
   )
   protected XMLGregorianCalendar createTime;
   protected Boolean networkResourceManagementEnabled;
   protected Integer defaultProxySwitchMaxNumPorts;
   protected List<DVSHealthCheckConfig> healthCheckConfig;
   protected List<DvsHostInfrastructureTrafficResource> infrastructureTrafficResourceConfig;
   protected List<DvsHostInfrastructureTrafficResource> netResourcePoolTrafficResourceConfig;
   protected String networkResourceControlVersion;
   protected List<DVSVmVnicNetworkResourcePool> vmVnicNetworkResourcePool;
   protected Integer pnicCapacityRatioForReservation;

   public String getUuid() {
      return this.uuid;
   }

   public void setUuid(String var1) {
      this.uuid = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public int getNumStandalonePorts() {
      return this.numStandalonePorts;
   }

   public void setNumStandalonePorts(int var1) {
      this.numStandalonePorts = var1;
   }

   public int getNumPorts() {
      return this.numPorts;
   }

   public void setNumPorts(int var1) {
      this.numPorts = var1;
   }

   public int getMaxPorts() {
      return this.maxPorts;
   }

   public void setMaxPorts(int var1) {
      this.maxPorts = var1;
   }

   public DVSUplinkPortPolicy getUplinkPortPolicy() {
      return this.uplinkPortPolicy;
   }

   public void setUplinkPortPolicy(DVSUplinkPortPolicy var1) {
      this.uplinkPortPolicy = var1;
   }

   public List<ManagedObjectReference> getUplinkPortgroup() {
      if (this.uplinkPortgroup == null) {
         this.uplinkPortgroup = new ArrayList();
      }

      return this.uplinkPortgroup;
   }

   public DVPortSetting getDefaultPortConfig() {
      return this.defaultPortConfig;
   }

   public void setDefaultPortConfig(DVPortSetting var1) {
      this.defaultPortConfig = var1;
   }

   public List<DistributedVirtualSwitchHostMember> getHost() {
      if (this.host == null) {
         this.host = new ArrayList();
      }

      return this.host;
   }

   public DistributedVirtualSwitchProductSpec getProductInfo() {
      return this.productInfo;
   }

   public void setProductInfo(DistributedVirtualSwitchProductSpec var1) {
      this.productInfo = var1;
   }

   public DistributedVirtualSwitchProductSpec getTargetInfo() {
      return this.targetInfo;
   }

   public void setTargetInfo(DistributedVirtualSwitchProductSpec var1) {
      this.targetInfo = var1;
   }

   public String getExtensionKey() {
      return this.extensionKey;
   }

   public void setExtensionKey(String var1) {
      this.extensionKey = var1;
   }

   public List<DistributedVirtualSwitchKeyedOpaqueBlob> getVendorSpecificConfig() {
      if (this.vendorSpecificConfig == null) {
         this.vendorSpecificConfig = new ArrayList();
      }

      return this.vendorSpecificConfig;
   }

   public DVSPolicy getPolicy() {
      return this.policy;
   }

   public void setPolicy(DVSPolicy var1) {
      this.policy = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public String getConfigVersion() {
      return this.configVersion;
   }

   public void setConfigVersion(String var1) {
      this.configVersion = var1;
   }

   public DVSContactInfo getContact() {
      return this.contact;
   }

   public void setContact(DVSContactInfo var1) {
      this.contact = var1;
   }

   public String getSwitchIpAddress() {
      return this.switchIpAddress;
   }

   public void setSwitchIpAddress(String var1) {
      this.switchIpAddress = var1;
   }

   public XMLGregorianCalendar getCreateTime() {
      return this.createTime;
   }

   public void setCreateTime(XMLGregorianCalendar var1) {
      this.createTime = var1;
   }

   public Boolean isNetworkResourceManagementEnabled() {
      return this.networkResourceManagementEnabled;
   }

   public void setNetworkResourceManagementEnabled(Boolean var1) {
      this.networkResourceManagementEnabled = var1;
   }

   public Integer getDefaultProxySwitchMaxNumPorts() {
      return this.defaultProxySwitchMaxNumPorts;
   }

   public void setDefaultProxySwitchMaxNumPorts(Integer var1) {
      this.defaultProxySwitchMaxNumPorts = var1;
   }

   public List<DVSHealthCheckConfig> getHealthCheckConfig() {
      if (this.healthCheckConfig == null) {
         this.healthCheckConfig = new ArrayList();
      }

      return this.healthCheckConfig;
   }

   public List<DvsHostInfrastructureTrafficResource> getInfrastructureTrafficResourceConfig() {
      if (this.infrastructureTrafficResourceConfig == null) {
         this.infrastructureTrafficResourceConfig = new ArrayList();
      }

      return this.infrastructureTrafficResourceConfig;
   }

   public List<DvsHostInfrastructureTrafficResource> getNetResourcePoolTrafficResourceConfig() {
      if (this.netResourcePoolTrafficResourceConfig == null) {
         this.netResourcePoolTrafficResourceConfig = new ArrayList();
      }

      return this.netResourcePoolTrafficResourceConfig;
   }

   public String getNetworkResourceControlVersion() {
      return this.networkResourceControlVersion;
   }

   public void setNetworkResourceControlVersion(String var1) {
      this.networkResourceControlVersion = var1;
   }

   public List<DVSVmVnicNetworkResourcePool> getVmVnicNetworkResourcePool() {
      if (this.vmVnicNetworkResourcePool == null) {
         this.vmVnicNetworkResourcePool = new ArrayList();
      }

      return this.vmVnicNetworkResourcePool;
   }

   public Integer getPnicCapacityRatioForReservation() {
      return this.pnicCapacityRatioForReservation;
   }

   public void setPnicCapacityRatioForReservation(Integer var1) {
      this.pnicCapacityRatioForReservation = var1;
   }
}
