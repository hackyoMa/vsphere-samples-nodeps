package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostNetworkPolicy",
   propOrder = {"security", "nicTeaming", "offloadPolicy", "shapingPolicy"}
)
public class HostNetworkPolicy extends DynamicData {
   protected HostNetworkSecurityPolicy security;
   protected HostNicTeamingPolicy nicTeaming;
   protected HostNetOffloadCapabilities offloadPolicy;
   protected HostNetworkTrafficShapingPolicy shapingPolicy;

   public HostNetworkSecurityPolicy getSecurity() {
      return this.security;
   }

   public void setSecurity(HostNetworkSecurityPolicy var1) {
      this.security = var1;
   }

   public HostNicTeamingPolicy getNicTeaming() {
      return this.nicTeaming;
   }

   public void setNicTeaming(HostNicTeamingPolicy var1) {
      this.nicTeaming = var1;
   }

   public HostNetOffloadCapabilities getOffloadPolicy() {
      return this.offloadPolicy;
   }

   public void setOffloadPolicy(HostNetOffloadCapabilities var1) {
      this.offloadPolicy = var1;
   }

   public HostNetworkTrafficShapingPolicy getShapingPolicy() {
      return this.shapingPolicy;
   }

   public void setShapingPolicy(HostNetworkTrafficShapingPolicy var1) {
      this.shapingPolicy = var1;
   }
}
