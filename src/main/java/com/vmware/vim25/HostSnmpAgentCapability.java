package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "HostSnmpAgentCapability"
)
@XmlEnum
public enum HostSnmpAgentCapability {
   COMPLETE,
   DIAGNOSTICS,
   CONFIGURATION;

   public String value() {
      return this.name();
   }

   public static HostSnmpAgentCapability fromValue(String var0) {
      return valueOf(var0);
   }
}
