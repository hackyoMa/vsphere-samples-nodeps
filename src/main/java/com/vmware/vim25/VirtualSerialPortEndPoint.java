package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualSerialPortEndPoint"
)
@XmlEnum
public enum VirtualSerialPortEndPoint {
   @XmlEnumValue("client")
   CLIENT("client"),
   @XmlEnumValue("server")
   SERVER("server");

   private final String value;

   private VirtualSerialPortEndPoint(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualSerialPortEndPoint fromValue(String var0) {
      VirtualSerialPortEndPoint[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualSerialPortEndPoint var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
