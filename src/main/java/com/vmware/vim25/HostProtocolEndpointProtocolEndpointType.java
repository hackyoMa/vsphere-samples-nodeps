package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostProtocolEndpointProtocolEndpointType"
)
@XmlEnum
public enum HostProtocolEndpointProtocolEndpointType {
   @XmlEnumValue("scsi")
   SCSI("scsi"),
   @XmlEnumValue("nfs")
   NFS("nfs"),
   @XmlEnumValue("nfs4x")
   NFS_4_X("nfs4x");

   private final String value;

   private HostProtocolEndpointProtocolEndpointType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static HostProtocolEndpointProtocolEndpointType fromValue(String var0) {
      HostProtocolEndpointProtocolEndpointType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         HostProtocolEndpointProtocolEndpointType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
