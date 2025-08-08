package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ReplicationDiskConfigFaultReasonForFault"
)
@XmlEnum
public enum ReplicationDiskConfigFaultReasonForFault {
   @XmlEnumValue("diskNotFound")
   DISK_NOT_FOUND("diskNotFound"),
   @XmlEnumValue("diskTypeNotSupported")
   DISK_TYPE_NOT_SUPPORTED("diskTypeNotSupported"),
   @XmlEnumValue("invalidDiskKey")
   INVALID_DISK_KEY("invalidDiskKey"),
   @XmlEnumValue("invalidDiskReplicationId")
   INVALID_DISK_REPLICATION_ID("invalidDiskReplicationId"),
   @XmlEnumValue("duplicateDiskReplicationId")
   DUPLICATE_DISK_REPLICATION_ID("duplicateDiskReplicationId"),
   @XmlEnumValue("invalidPersistentFilePath")
   INVALID_PERSISTENT_FILE_PATH("invalidPersistentFilePath"),
   @XmlEnumValue("reconfigureDiskReplicationIdNotAllowed")
   RECONFIGURE_DISK_REPLICATION_ID_NOT_ALLOWED("reconfigureDiskReplicationIdNotAllowed");

   private final String value;

   private ReplicationDiskConfigFaultReasonForFault(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ReplicationDiskConfigFaultReasonForFault fromValue(String var0) {
      ReplicationDiskConfigFaultReasonForFault[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ReplicationDiskConfigFaultReasonForFault var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
