package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSConfigSpec",
   propOrder = {"configVersion", "name", "numStandalonePorts", "maxPorts", "uplinkPortPolicy", "uplinkPortgroup", "defaultPortConfig", "host", "extensionKey", "description", "policy", "vendorSpecificConfig", "contact", "switchIpAddress", "defaultProxySwitchMaxNumPorts", "infrastructureTrafficResourceConfig", "netResourcePoolTrafficResourceConfig", "networkResourceControlVersion"}
)
@XmlSeeAlso({VMwareDVSConfigSpec.class})
public class DVSConfigSpec extends DynamicData {
   protected String configVersion;
   protected String name;
   protected Integer numStandalonePorts;
   protected Integer maxPorts;
   protected DVSUplinkPortPolicy uplinkPortPolicy;
   protected List<ManagedObjectReference> uplinkPortgroup;
   protected DVPortSetting defaultPortConfig;
   protected List<DistributedVirtualSwitchHostMemberConfigSpec> host;
   protected String extensionKey;
   protected String description;
   protected DVSPolicy policy;
   protected List<DistributedVirtualSwitchKeyedOpaqueBlob> vendorSpecificConfig;
   protected DVSContactInfo contact;
   protected String switchIpAddress;
   protected Integer defaultProxySwitchMaxNumPorts;
   protected List<DvsHostInfrastructureTrafficResource> infrastructureTrafficResourceConfig;
   protected List<DvsHostInfrastructureTrafficResource> netResourcePoolTrafficResourceConfig;
   protected String networkResourceControlVersion;

   public String getConfigVersion() {
      return this.configVersion;
   }

   public void setConfigVersion(String var1) {
      this.configVersion = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public Integer getNumStandalonePorts() {
      return this.numStandalonePorts;
   }

   public void setNumStandalonePorts(Integer var1) {
      this.numStandalonePorts = var1;
   }

   public Integer getMaxPorts() {
      return this.maxPorts;
   }

   public void setMaxPorts(Integer var1) {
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

   public List<DistributedVirtualSwitchHostMemberConfigSpec> getHost() {
      if (this.host == null) {
         this.host = new ArrayList();
      }

      return this.host;
   }

   public String getExtensionKey() {
      return this.extensionKey;
   }

   public void setExtensionKey(String var1) {
      this.extensionKey = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public DVSPolicy getPolicy() {
      return this.policy;
   }

   public void setPolicy(DVSPolicy var1) {
      this.policy = var1;
   }

   public List<DistributedVirtualSwitchKeyedOpaqueBlob> getVendorSpecificConfig() {
      if (this.vendorSpecificConfig == null) {
         this.vendorSpecificConfig = new ArrayList();
      }

      return this.vendorSpecificConfig;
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

   public Integer getDefaultProxySwitchMaxNumPorts() {
      return this.defaultProxySwitchMaxNumPorts;
   }

   public void setDefaultProxySwitchMaxNumPorts(Integer var1) {
      this.defaultProxySwitchMaxNumPorts = var1;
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
}
