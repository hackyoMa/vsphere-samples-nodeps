package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ClusterProfileServiceType"
)
@XmlEnum
public enum ClusterProfileServiceType {
   DRS,
   HA,
   DPM,
   FT;

   public String value() {
      return this.name();
   }

   public static ClusterProfileServiceType fromValue(String var0) {
      return valueOf(var0);
   }
}
