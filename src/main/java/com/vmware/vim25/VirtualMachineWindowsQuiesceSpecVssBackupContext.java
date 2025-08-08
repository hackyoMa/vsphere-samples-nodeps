package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineWindowsQuiesceSpecVssBackupContext"
)
@XmlEnum
public enum VirtualMachineWindowsQuiesceSpecVssBackupContext {
   @XmlEnumValue("ctx_auto")
   CTX_AUTO("ctx_auto"),
   @XmlEnumValue("ctx_backup")
   CTX_BACKUP("ctx_backup"),
   @XmlEnumValue("ctx_file_share_backup")
   CTX_FILE_SHARE_BACKUP("ctx_file_share_backup");

   private final String value;

   private VirtualMachineWindowsQuiesceSpecVssBackupContext(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineWindowsQuiesceSpecVssBackupContext fromValue(String var0) {
      VirtualMachineWindowsQuiesceSpecVssBackupContext[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineWindowsQuiesceSpecVssBackupContext var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
