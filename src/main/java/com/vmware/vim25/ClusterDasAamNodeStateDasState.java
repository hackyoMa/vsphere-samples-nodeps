package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "ClusterDasAamNodeStateDasState"
)
@XmlEnum
public enum ClusterDasAamNodeStateDasState {
   @XmlEnumValue("uninitialized")
   UNINITIALIZED("uninitialized"),
   @XmlEnumValue("initialized")
   INITIALIZED("initialized"),
   @XmlEnumValue("configuring")
   CONFIGURING("configuring"),
   @XmlEnumValue("unconfiguring")
   UNCONFIGURING("unconfiguring"),
   @XmlEnumValue("running")
   RUNNING("running"),
   @XmlEnumValue("error")
   ERROR("error"),
   @XmlEnumValue("agentShutdown")
   AGENT_SHUTDOWN("agentShutdown"),
   @XmlEnumValue("nodeFailed")
   NODE_FAILED("nodeFailed");

   private final String value;

   private ClusterDasAamNodeStateDasState(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static ClusterDasAamNodeStateDasState fromValue(String var0) {
      ClusterDasAamNodeStateDasState[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         ClusterDasAamNodeStateDasState var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
