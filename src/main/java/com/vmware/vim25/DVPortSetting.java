package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVPortSetting",
   propOrder = {"blocked", "vmDirectPathGen2Allowed", "inShapingPolicy", "outShapingPolicy", "vendorSpecificConfig", "networkResourcePoolKey", "filterPolicy"}
)
@XmlSeeAlso({VMwareDVSPortSetting.class})
public class DVPortSetting extends DynamicData {
   protected BoolPolicy blocked;
   protected BoolPolicy vmDirectPathGen2Allowed;
   protected DVSTrafficShapingPolicy inShapingPolicy;
   protected DVSTrafficShapingPolicy outShapingPolicy;
   protected DVSVendorSpecificConfig vendorSpecificConfig;
   protected StringPolicy networkResourcePoolKey;
   protected DvsFilterPolicy filterPolicy;

   public BoolPolicy getBlocked() {
      return this.blocked;
   }

   public void setBlocked(BoolPolicy var1) {
      this.blocked = var1;
   }

   public BoolPolicy getVmDirectPathGen2Allowed() {
      return this.vmDirectPathGen2Allowed;
   }

   public void setVmDirectPathGen2Allowed(BoolPolicy var1) {
      this.vmDirectPathGen2Allowed = var1;
   }

   public DVSTrafficShapingPolicy getInShapingPolicy() {
      return this.inShapingPolicy;
   }

   public void setInShapingPolicy(DVSTrafficShapingPolicy var1) {
      this.inShapingPolicy = var1;
   }

   public DVSTrafficShapingPolicy getOutShapingPolicy() {
      return this.outShapingPolicy;
   }

   public void setOutShapingPolicy(DVSTrafficShapingPolicy var1) {
      this.outShapingPolicy = var1;
   }

   public DVSVendorSpecificConfig getVendorSpecificConfig() {
      return this.vendorSpecificConfig;
   }

   public void setVendorSpecificConfig(DVSVendorSpecificConfig var1) {
      this.vendorSpecificConfig = var1;
   }

   public StringPolicy getNetworkResourcePoolKey() {
      return this.networkResourcePoolKey;
   }

   public void setNetworkResourcePoolKey(StringPolicy var1) {
      this.networkResourcePoolKey = var1;
   }

   public DvsFilterPolicy getFilterPolicy() {
      return this.filterPolicy;
   }

   public void setFilterPolicy(DvsFilterPolicy var1) {
      this.filterPolicy = var1;
   }
}
