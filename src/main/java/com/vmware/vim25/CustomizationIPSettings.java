package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationIPSettings",
   propOrder = {"ip", "subnetMask", "gateway", "ipV6Spec", "dnsServerList", "dnsDomain", "primaryWINS", "secondaryWINS", "netBIOS"}
)
public class CustomizationIPSettings extends DynamicData {
   @XmlElement(
      required = true
   )
   protected CustomizationIpGenerator ip;
   protected String subnetMask;
   protected List<String> gateway;
   protected CustomizationIPSettingsIpV6AddressSpec ipV6Spec;
   protected List<String> dnsServerList;
   protected String dnsDomain;
   protected String primaryWINS;
   protected String secondaryWINS;
   protected CustomizationNetBIOSMode netBIOS;

   public CustomizationIpGenerator getIp() {
      return this.ip;
   }

   public void setIp(CustomizationIpGenerator var1) {
      this.ip = var1;
   }

   public String getSubnetMask() {
      return this.subnetMask;
   }

   public void setSubnetMask(String var1) {
      this.subnetMask = var1;
   }

   public List<String> getGateway() {
      if (this.gateway == null) {
         this.gateway = new ArrayList();
      }

      return this.gateway;
   }

   public CustomizationIPSettingsIpV6AddressSpec getIpV6Spec() {
      return this.ipV6Spec;
   }

   public void setIpV6Spec(CustomizationIPSettingsIpV6AddressSpec var1) {
      this.ipV6Spec = var1;
   }

   public List<String> getDnsServerList() {
      if (this.dnsServerList == null) {
         this.dnsServerList = new ArrayList();
      }

      return this.dnsServerList;
   }

   public String getDnsDomain() {
      return this.dnsDomain;
   }

   public void setDnsDomain(String var1) {
      this.dnsDomain = var1;
   }

   public String getPrimaryWINS() {
      return this.primaryWINS;
   }

   public void setPrimaryWINS(String var1) {
      this.primaryWINS = var1;
   }

   public String getSecondaryWINS() {
      return this.secondaryWINS;
   }

   public void setSecondaryWINS(String var1) {
      this.secondaryWINS = var1;
   }

   public CustomizationNetBIOSMode getNetBIOS() {
      return this.netBIOS;
   }

   public void setNetBIOS(CustomizationNetBIOSMode var1) {
      this.netBIOS = var1;
   }
}
