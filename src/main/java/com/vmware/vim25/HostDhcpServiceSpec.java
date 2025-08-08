package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDhcpServiceSpec",
   propOrder = {"virtualSwitch", "defaultLeaseDuration", "leaseBeginIp", "leaseEndIp", "maxLeaseDuration", "unlimitedLease", "ipSubnetAddr", "ipSubnetMask"}
)
public class HostDhcpServiceSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String virtualSwitch;
   protected int defaultLeaseDuration;
   @XmlElement(
      required = true
   )
   protected String leaseBeginIp;
   @XmlElement(
      required = true
   )
   protected String leaseEndIp;
   protected int maxLeaseDuration;
   protected boolean unlimitedLease;
   @XmlElement(
      required = true
   )
   protected String ipSubnetAddr;
   @XmlElement(
      required = true
   )
   protected String ipSubnetMask;

   public String getVirtualSwitch() {
      return this.virtualSwitch;
   }

   public void setVirtualSwitch(String var1) {
      this.virtualSwitch = var1;
   }

   public int getDefaultLeaseDuration() {
      return this.defaultLeaseDuration;
   }

   public void setDefaultLeaseDuration(int var1) {
      this.defaultLeaseDuration = var1;
   }

   public String getLeaseBeginIp() {
      return this.leaseBeginIp;
   }

   public void setLeaseBeginIp(String var1) {
      this.leaseBeginIp = var1;
   }

   public String getLeaseEndIp() {
      return this.leaseEndIp;
   }

   public void setLeaseEndIp(String var1) {
      this.leaseEndIp = var1;
   }

   public int getMaxLeaseDuration() {
      return this.maxLeaseDuration;
   }

   public void setMaxLeaseDuration(int var1) {
      this.maxLeaseDuration = var1;
   }

   public boolean isUnlimitedLease() {
      return this.unlimitedLease;
   }

   public void setUnlimitedLease(boolean var1) {
      this.unlimitedLease = var1;
   }

   public String getIpSubnetAddr() {
      return this.ipSubnetAddr;
   }

   public void setIpSubnetAddr(String var1) {
      this.ipSubnetAddr = var1;
   }

   public String getIpSubnetMask() {
      return this.ipSubnetMask;
   }

   public void setIpSubnetMask(String var1) {
      this.ipSubnetMask = var1;
   }
}
