package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DVSNetworkResourceManagementCapability",
   propOrder = {"networkResourceManagementSupported", "networkResourcePoolHighShareValue", "qosSupported", "userDefinedNetworkResourcePoolsSupported", "networkResourceControlVersion3Supported", "userDefinedInfraTrafficPoolSupported"}
)
public class DVSNetworkResourceManagementCapability extends DynamicData {
   protected boolean networkResourceManagementSupported;
   protected int networkResourcePoolHighShareValue;
   protected boolean qosSupported;
   protected boolean userDefinedNetworkResourcePoolsSupported;
   protected Boolean networkResourceControlVersion3Supported;
   protected Boolean userDefinedInfraTrafficPoolSupported;

   public boolean isNetworkResourceManagementSupported() {
      return this.networkResourceManagementSupported;
   }

   public void setNetworkResourceManagementSupported(boolean var1) {
      this.networkResourceManagementSupported = var1;
   }

   public int getNetworkResourcePoolHighShareValue() {
      return this.networkResourcePoolHighShareValue;
   }

   public void setNetworkResourcePoolHighShareValue(int var1) {
      this.networkResourcePoolHighShareValue = var1;
   }

   public boolean isQosSupported() {
      return this.qosSupported;
   }

   public void setQosSupported(boolean var1) {
      this.qosSupported = var1;
   }

   public boolean isUserDefinedNetworkResourcePoolsSupported() {
      return this.userDefinedNetworkResourcePoolsSupported;
   }

   public void setUserDefinedNetworkResourcePoolsSupported(boolean var1) {
      this.userDefinedNetworkResourcePoolsSupported = var1;
   }

   public Boolean isNetworkResourceControlVersion3Supported() {
      return this.networkResourceControlVersion3Supported;
   }

   public void setNetworkResourceControlVersion3Supported(Boolean var1) {
      this.networkResourceControlVersion3Supported = var1;
   }

   public Boolean isUserDefinedInfraTrafficPoolSupported() {
      return this.userDefinedInfraTrafficPoolSupported;
   }

   public void setUserDefinedInfraTrafficPoolSupported(Boolean var1) {
      this.userDefinedInfraTrafficPoolSupported = var1;
   }
}
