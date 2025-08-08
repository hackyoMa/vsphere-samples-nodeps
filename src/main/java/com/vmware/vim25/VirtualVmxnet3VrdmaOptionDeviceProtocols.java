package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualVmxnet3VrdmaOptionDeviceProtocols"
)
@XmlEnum
public enum VirtualVmxnet3VrdmaOptionDeviceProtocols {
   @XmlEnumValue("rocev1")
   ROCEV_1("rocev1"),
   @XmlEnumValue("rocev2")
   ROCEV_2("rocev2");

   private final String value;

   private VirtualVmxnet3VrdmaOptionDeviceProtocols(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualVmxnet3VrdmaOptionDeviceProtocols fromValue(String var0) {
      VirtualVmxnet3VrdmaOptionDeviceProtocols[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualVmxnet3VrdmaOptionDeviceProtocols var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
