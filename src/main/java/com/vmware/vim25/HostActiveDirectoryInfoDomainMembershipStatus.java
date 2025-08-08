package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostActiveDirectoryInfoDomainMembershipStatus"
)
@XmlEnum
public enum HostActiveDirectoryInfoDomainMembershipStatus {
   @XmlEnumValue("unknown")
   UNKNOWN("unknown"),
   @XmlEnumValue("ok")
   OK("ok"),
   @XmlEnumValue("noServers")
   NO_SERVERS("noServers"),
   @XmlEnumValue("clientTrustBroken")
   CLIENT_TRUST_BROKEN("clientTrustBroken"),
   @XmlEnumValue("serverTrustBroken")
   SERVER_TRUST_BROKEN("serverTrustBroken"),
   @XmlEnumValue("inconsistentTrust")
   INCONSISTENT_TRUST("inconsistentTrust"),
   @XmlEnumValue("otherProblem")
   OTHER_PROBLEM("otherProblem");

   private final String value;

   private HostActiveDirectoryInfoDomainMembershipStatus(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostActiveDirectoryInfoDomainMembershipStatus fromValue(String var0) {
      HostActiveDirectoryInfoDomainMembershipStatus[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostActiveDirectoryInfoDomainMembershipStatus var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
