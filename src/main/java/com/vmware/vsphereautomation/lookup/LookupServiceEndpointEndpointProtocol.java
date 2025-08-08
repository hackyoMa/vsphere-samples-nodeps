package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "LookupServiceEndpointEndpointProtocol"
)
@XmlEnum
public enum LookupServiceEndpointEndpointProtocol {
   @XmlEnumValue("vmomi")
   VMOMI("vmomi"),
   @XmlEnumValue("wsTrust")
   WS_TRUST("wsTrust"),
   @XmlEnumValue("rest")
   REST("rest"),
   @XmlEnumValue("http")
   HTTP("http"),
   @XmlEnumValue("unknown")
   UNKNOWN("unknown");

   private final String value;

   private LookupServiceEndpointEndpointProtocol(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static LookupServiceEndpointEndpointProtocol fromValue(String var0) {
      LookupServiceEndpointEndpointProtocol[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         LookupServiceEndpointEndpointProtocol var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
