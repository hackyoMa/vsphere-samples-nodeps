package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVPortgroupConfigSpec",
   propOrder = {"configVersion", "name", "numPorts", "portNameFormat", "defaultPortConfig", "description", "type", "scope", "policy", "vendorSpecificConfig", "autoExpand", "vmVnicNetworkResourcePoolKey"}
)
public class DVPortgroupConfigSpec extends DynamicData {
   protected String configVersion;
   protected String name;
   protected Integer numPorts;
   protected String portNameFormat;
   protected DVPortSetting defaultPortConfig;
   protected String description;
   protected String type;
   protected List<ManagedObjectReference> scope;
   protected DVPortgroupPolicy policy;
   protected List<DistributedVirtualSwitchKeyedOpaqueBlob> vendorSpecificConfig;
   protected Boolean autoExpand;
   protected String vmVnicNetworkResourcePoolKey;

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

   public Integer getNumPorts() {
      return this.numPorts;
   }

   public void setNumPorts(Integer var1) {
      this.numPorts = var1;
   }

   public String getPortNameFormat() {
      return this.portNameFormat;
   }

   public void setPortNameFormat(String var1) {
      this.portNameFormat = var1;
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

   public List<ManagedObjectReference> getScope() {
      if (this.scope == null) {
         this.scope = new ArrayList();
      }

      return this.scope;
   }

   public DVPortgroupPolicy getPolicy() {
      return this.policy;
   }

   public void setPolicy(DVPortgroupPolicy var1) {
      this.policy = var1;
   }

   public List<DistributedVirtualSwitchKeyedOpaqueBlob> getVendorSpecificConfig() {
      if (this.vendorSpecificConfig == null) {
         this.vendorSpecificConfig = new ArrayList();
      }

      return this.vendorSpecificConfig;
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
}
