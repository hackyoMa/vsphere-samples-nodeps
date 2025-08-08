package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DistributedVirtualSwitchNicTeamingPolicyMode"
)
@XmlEnum
public enum DistributedVirtualSwitchNicTeamingPolicyMode {
   @XmlEnumValue("loadbalance_ip")
   LOADBALANCE_IP("loadbalance_ip"),
   @XmlEnumValue("loadbalance_srcmac")
   LOADBALANCE_SRCMAC("loadbalance_srcmac"),
   @XmlEnumValue("loadbalance_srcid")
   LOADBALANCE_SRCID("loadbalance_srcid"),
   @XmlEnumValue("failover_explicit")
   FAILOVER_EXPLICIT("failover_explicit"),
   @XmlEnumValue("loadbalance_loadbased")
   LOADBALANCE_LOADBASED("loadbalance_loadbased");

   private final String value;

   private DistributedVirtualSwitchNicTeamingPolicyMode(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DistributedVirtualSwitchNicTeamingPolicyMode fromValue(String var0) {
      DistributedVirtualSwitchNicTeamingPolicyMode[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DistributedVirtualSwitchNicTeamingPolicyMode var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
