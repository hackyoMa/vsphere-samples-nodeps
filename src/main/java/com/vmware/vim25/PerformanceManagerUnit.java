package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "PerformanceManagerUnit"
)
@XmlEnum
public enum PerformanceManagerUnit {
   @XmlEnumValue("percent")
   PERCENT("percent"),
   @XmlEnumValue("kiloBytes")
   KILO_BYTES("kiloBytes"),
   @XmlEnumValue("megaBytes")
   MEGA_BYTES("megaBytes"),
   @XmlEnumValue("megaHertz")
   MEGA_HERTZ("megaHertz"),
   @XmlEnumValue("number")
   NUMBER("number"),
   @XmlEnumValue("microsecond")
   MICROSECOND("microsecond"),
   @XmlEnumValue("millisecond")
   MILLISECOND("millisecond"),
   @XmlEnumValue("second")
   SECOND("second"),
   @XmlEnumValue("kiloBytesPerSecond")
   KILO_BYTES_PER_SECOND("kiloBytesPerSecond"),
   @XmlEnumValue("megaBytesPerSecond")
   MEGA_BYTES_PER_SECOND("megaBytesPerSecond"),
   @XmlEnumValue("watt")
   WATT("watt"),
   @XmlEnumValue("joule")
   JOULE("joule"),
   @XmlEnumValue("teraBytes")
   TERA_BYTES("teraBytes");

   private final String value;

   private PerformanceManagerUnit(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static PerformanceManagerUnit fromValue(String var0) {
      PerformanceManagerUnit[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         PerformanceManagerUnit var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
