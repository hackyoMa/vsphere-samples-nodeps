package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDnsConfig",
   propOrder = {"dhcp", "virtualNicDevice", "ipv6VirtualNicDevice", "hostName", "domainName", "address", "searchDomain"}
)
@XmlSeeAlso({HostDnsConfigSpec.class})
public class HostDnsConfig extends DynamicData {
   protected boolean dhcp;
   protected String virtualNicDevice;
   protected String ipv6VirtualNicDevice;
   @XmlElement(
      required = true
   )
   protected String hostName;
   @XmlElement(
      required = true
   )
   protected String domainName;
   protected List<String> address;
   protected List<String> searchDomain;

   public boolean isDhcp() {
      return this.dhcp;
   }

   public void setDhcp(boolean var1) {
      this.dhcp = var1;
   }

   public String getVirtualNicDevice() {
      return this.virtualNicDevice;
   }

   public void setVirtualNicDevice(String var1) {
      this.virtualNicDevice = var1;
   }

   public String getIpv6VirtualNicDevice() {
      return this.ipv6VirtualNicDevice;
   }

   public void setIpv6VirtualNicDevice(String var1) {
      this.ipv6VirtualNicDevice = var1;
   }

   public String getHostName() {
      return this.hostName;
   }

   public void setHostName(String var1) {
      this.hostName = var1;
   }

   public String getDomainName() {
      return this.domainName;
   }

   public void setDomainName(String var1) {
      this.domainName = var1;
   }

   public List<String> getAddress() {
      if (this.address == null) {
         this.address = new ArrayList();
      }

      return this.address;
   }

   public List<String> getSearchDomain() {
      if (this.searchDomain == null) {
         this.searchDomain = new ArrayList();
      }

      return this.searchDomain;
   }
}
