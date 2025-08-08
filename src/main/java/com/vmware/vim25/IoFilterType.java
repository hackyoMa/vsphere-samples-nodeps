package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "IoFilterType"
)
@XmlEnum
public enum IoFilterType {
   @XmlEnumValue("cache")
   CACHE("cache"),
   @XmlEnumValue("replication")
   REPLICATION("replication"),
   @XmlEnumValue("encryption")
   ENCRYPTION("encryption"),
   @XmlEnumValue("compression")
   COMPRESSION("compression"),
   @XmlEnumValue("inspection")
   INSPECTION("inspection"),
   @XmlEnumValue("datastoreIoControl")
   DATASTORE_IO_CONTROL("datastoreIoControl"),
   @XmlEnumValue("dataProvider")
   DATA_PROVIDER("dataProvider");

   private final String value;

   private IoFilterType(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static IoFilterType fromValue(String var0) {
      IoFilterType[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         IoFilterType var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
