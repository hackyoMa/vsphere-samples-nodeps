package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "IpPool",
   propOrder = {"id", "name", "ipv4Config", "ipv6Config", "dnsDomain", "dnsSearchPath", "hostPrefix", "httpProxy", "networkAssociation", "availableIpv4Addresses", "availableIpv6Addresses", "allocatedIpv4Addresses", "allocatedIpv6Addresses"}
)
public class IpPool extends DynamicData {
   protected Integer id;
   protected String name;
   protected IpPoolIpPoolConfigInfo ipv4Config;
   protected IpPoolIpPoolConfigInfo ipv6Config;
   protected String dnsDomain;
   protected String dnsSearchPath;
   protected String hostPrefix;
   protected String httpProxy;
   protected List<IpPoolAssociation> networkAssociation;
   protected Integer availableIpv4Addresses;
   protected Integer availableIpv6Addresses;
   protected Integer allocatedIpv4Addresses;
   protected Integer allocatedIpv6Addresses;

   public Integer getId() {
      return this.id;
   }

   public void setId(Integer var1) {
      this.id = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public IpPoolIpPoolConfigInfo getIpv4Config() {
      return this.ipv4Config;
   }

   public void setIpv4Config(IpPoolIpPoolConfigInfo var1) {
      this.ipv4Config = var1;
   }

   public IpPoolIpPoolConfigInfo getIpv6Config() {
      return this.ipv6Config;
   }

   public void setIpv6Config(IpPoolIpPoolConfigInfo var1) {
      this.ipv6Config = var1;
   }

   public String getDnsDomain() {
      return this.dnsDomain;
   }

   public void setDnsDomain(String var1) {
      this.dnsDomain = var1;
   }

   public String getDnsSearchPath() {
      return this.dnsSearchPath;
   }

   public void setDnsSearchPath(String var1) {
      this.dnsSearchPath = var1;
   }

   public String getHostPrefix() {
      return this.hostPrefix;
   }

   public void setHostPrefix(String var1) {
      this.hostPrefix = var1;
   }

   public String getHttpProxy() {
      return this.httpProxy;
   }

   public void setHttpProxy(String var1) {
      this.httpProxy = var1;
   }

   public List<IpPoolAssociation> getNetworkAssociation() {
      if (this.networkAssociation == null) {
         this.networkAssociation = new ArrayList();
      }

      return this.networkAssociation;
   }

   public Integer getAvailableIpv4Addresses() {
      return this.availableIpv4Addresses;
   }

   public void setAvailableIpv4Addresses(Integer var1) {
      this.availableIpv4Addresses = var1;
   }

   public Integer getAvailableIpv6Addresses() {
      return this.availableIpv6Addresses;
   }

   public void setAvailableIpv6Addresses(Integer var1) {
      this.availableIpv6Addresses = var1;
   }

   public Integer getAllocatedIpv4Addresses() {
      return this.allocatedIpv4Addresses;
   }

   public void setAllocatedIpv4Addresses(Integer var1) {
      this.allocatedIpv4Addresses = var1;
   }

   public Integer getAllocatedIpv6Addresses() {
      return this.allocatedIpv6Addresses;
   }

   public void setAllocatedIpv6Addresses(Integer var1) {
      this.allocatedIpv6Addresses = var1;
   }
}
