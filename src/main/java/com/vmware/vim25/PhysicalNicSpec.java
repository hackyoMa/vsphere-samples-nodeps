package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "PhysicalNicSpec",
   propOrder = {"ip", "linkSpeed", "enableEnhancedNetworkingStack"}
)
public class PhysicalNicSpec extends DynamicData {
   protected HostIpConfig ip;
   protected PhysicalNicLinkInfo linkSpeed;
   protected Boolean enableEnhancedNetworkingStack;

   public HostIpConfig getIp() {
      return this.ip;
   }

   public void setIp(HostIpConfig var1) {
      this.ip = var1;
   }

   public PhysicalNicLinkInfo getLinkSpeed() {
      return this.linkSpeed;
   }

   public void setLinkSpeed(PhysicalNicLinkInfo var1) {
      this.linkSpeed = var1;
   }

   public Boolean isEnableEnhancedNetworkingStack() {
      return this.enableEnhancedNetworkingStack;
   }

   public void setEnableEnhancedNetworkingStack(Boolean var1) {
      this.enableEnhancedNetworkingStack = var1;
   }
}
