package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostInternetScsiHbaDiscoveryProperties",
   propOrder = {"iSnsDiscoveryEnabled", "iSnsDiscoveryMethod", "iSnsHost", "slpDiscoveryEnabled", "slpDiscoveryMethod", "slpHost", "staticTargetDiscoveryEnabled", "sendTargetsDiscoveryEnabled"}
)
public class HostInternetScsiHbaDiscoveryProperties extends DynamicData {
   protected boolean iSnsDiscoveryEnabled;
   protected String iSnsDiscoveryMethod;
   protected String iSnsHost;
   protected boolean slpDiscoveryEnabled;
   protected String slpDiscoveryMethod;
   protected String slpHost;
   protected boolean staticTargetDiscoveryEnabled;
   protected boolean sendTargetsDiscoveryEnabled;

   public boolean isISnsDiscoveryEnabled() {
      return this.iSnsDiscoveryEnabled;
   }

   public void setISnsDiscoveryEnabled(boolean var1) {
      this.iSnsDiscoveryEnabled = var1;
   }

   public String getISnsDiscoveryMethod() {
      return this.iSnsDiscoveryMethod;
   }

   public void setISnsDiscoveryMethod(String var1) {
      this.iSnsDiscoveryMethod = var1;
   }

   public String getISnsHost() {
      return this.iSnsHost;
   }

   public void setISnsHost(String var1) {
      this.iSnsHost = var1;
   }

   public boolean isSlpDiscoveryEnabled() {
      return this.slpDiscoveryEnabled;
   }

   public void setSlpDiscoveryEnabled(boolean var1) {
      this.slpDiscoveryEnabled = var1;
   }

   public String getSlpDiscoveryMethod() {
      return this.slpDiscoveryMethod;
   }

   public void setSlpDiscoveryMethod(String var1) {
      this.slpDiscoveryMethod = var1;
   }

   public String getSlpHost() {
      return this.slpHost;
   }

   public void setSlpHost(String var1) {
      this.slpHost = var1;
   }

   public boolean isStaticTargetDiscoveryEnabled() {
      return this.staticTargetDiscoveryEnabled;
   }

   public void setStaticTargetDiscoveryEnabled(boolean var1) {
      this.staticTargetDiscoveryEnabled = var1;
   }

   public boolean isSendTargetsDiscoveryEnabled() {
      return this.sendTargetsDiscoveryEnabled;
   }

   public void setSendTargetsDiscoveryEnabled(boolean var1) {
      this.sendTargetsDiscoveryEnabled = var1;
   }
}
