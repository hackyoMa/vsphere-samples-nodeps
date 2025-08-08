package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVPortgroupConfigInfo",
   propOrder = {"key", "name", "numPorts", "distributedVirtualSwitch", "defaultPortConfig", "description", "type", "policy", "portNameFormat", "scope", "vendorSpecificConfig", "configVersion", "autoExpand", "vmVnicNetworkResourcePoolKey", "uplink"}
)
public class DVPortgroupConfigInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String name;
   protected int numPorts;
   protected ManagedObjectReference distributedVirtualSwitch;
   protected DVPortSetting defaultPortConfig;
   protected String description;
   @XmlElement(
      required = true
   )
   protected String type;
   @XmlElement(
      required = true
   )
   protected DVPortgroupPolicy policy;
   protected String portNameFormat;
   protected List<ManagedObjectReference> scope;
   protected List<DistributedVirtualSwitchKeyedOpaqueBlob> vendorSpecificConfig;
   protected String configVersion;
   protected Boolean autoExpand;
   protected String vmVnicNetworkResourcePoolKey;
   protected Boolean uplink;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public int getNumPorts() {
      return this.numPorts;
   }

   public void setNumPorts(int var1) {
      this.numPorts = var1;
   }

   public ManagedObjectReference getDistributedVirtualSwitch() {
      return this.distributedVirtualSwitch;
   }

   public void setDistributedVirtualSwitch(ManagedObjectReference var1) {
      this.distributedVirtualSwitch = var1;
   }

   public DVPortSetting getDefaultPortConfig() {
      return this.defaultPortConfig;
   }

   public void setDefaultPortConfig(DVPortSetting var1) {
      this.defaultPortConfig = var1;
   }

   public String getDescription() {
      return this.description;
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public DVPortgroupPolicy getPolicy() {
      return this.policy;
   }

   public void setPolicy(DVPortgroupPolicy var1) {
      this.policy = var1;
   }

   public String getPortNameFormat() {
      return this.portNameFormat;
   }

   public void setPortNameFormat(String var1) {
      this.portNameFormat = var1;
   }

   public List<ManagedObjectReference> getScope() {
      if (this.scope == null) {
         this.scope = new ArrayList();
      }

      return this.scope;
   }

   public List<DistributedVirtualSwitchKeyedOpaqueBlob> getVendorSpecificConfig() {
      if (this.vendorSpecificConfig == null) {
         this.vendorSpecificConfig = new ArrayList();
      }

      return this.vendorSpecificConfig;
   }

   public String getConfigVersion() {
      return this.configVersion;
   }

   public void setConfigVersion(String var1) {
      this.configVersion = var1;
   }

   public Boolean isAutoExpand() {
      return this.autoExpand;
   }

   public void setAutoExpand(Boolean var1) {
      this.autoExpand = var1;
   }

   public String getVmVnicNetworkResourcePoolKey() {
      return this.vmVnicNetworkResourcePoolKey;
   }

   public void setVmVnicNetworkResourcePoolKey(String var1) {
      this.vmVnicNetworkResourcePoolKey = var1;
   }

   public Boolean isUplink() {
      return this.uplink;
   }

   public void setUplink(Boolean var1) {
      this.uplink = var1;
   }
}
