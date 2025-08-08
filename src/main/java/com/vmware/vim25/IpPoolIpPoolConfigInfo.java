package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "IpPoolIpPoolConfigInfo",
   propOrder = {"subnetAddress", "netmask", "gateway", "range", "dns", "dhcpServerAvailable", "ipPoolEnabled"}
)
public class IpPoolIpPoolConfigInfo extends DynamicData {
   protected String subnetAddress;
   protected String netmask;
   protected String gateway;
   protected String range;
   protected List<String> dns;
   protected Boolean dhcpServerAvailable;
   protected Boolean ipPoolEnabled;

   public String getSubnetAddress() {
      return this.subnetAddress;
   }

   public void setSubnetAddress(String var1) {
      this.subnetAddress = var1;
   }

   public String getNetmask() {
      return this.netmask;
   }

   public void setNetmask(String var1) {
      this.netmask = var1;
   }

   public String getGateway() {
      return this.gateway;
   }

   public void setGateway(String var1) {
      this.gateway = var1;
   }

   public String getRange() {
      return this.range;
   }

   public void setRange(String var1) {
      this.range = var1;
   }

   public List<String> getDns() {
      if (this.dns == null) {
         this.dns = new ArrayList();
      }

      return this.dns;
   }

   public Boolean isDhcpServerAvailable() {
      return this.dhcpServerAvailable;
   }

   public void setDhcpServerAvailable(Boolean var1) {
      this.dhcpServerAvailable = var1;
   }

   public Boolean isIpPoolEnabled() {
      return this.ipPoolEnabled;
   }

   public void setIpPoolEnabled(Boolean var1) {
      this.ipPoolEnabled = var1;
   }
}
