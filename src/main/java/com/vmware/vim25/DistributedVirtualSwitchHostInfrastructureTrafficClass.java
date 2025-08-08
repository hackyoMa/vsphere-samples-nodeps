package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "DistributedVirtualSwitchHostInfrastructureTrafficClass"
)
@XmlEnum
public enum DistributedVirtualSwitchHostInfrastructureTrafficClass {
   @XmlEnumValue("management")
   MANAGEMENT("management"),
   @XmlEnumValue("faultTolerance")
   FAULT_TOLERANCE("faultTolerance"),
   @XmlEnumValue("vmotion")
   VMOTION("vmotion"),
   @XmlEnumValue("virtualMachine")
   VIRTUAL_MACHINE("virtualMachine"),
   @XmlEnumValue("iSCSI")
   I_SCSI("iSCSI"),
   @XmlEnumValue("nfs")
   NFS("nfs"),
   @XmlEnumValue("hbr")
   HBR("hbr"),
   @XmlEnumValue("vsan")
   VSAN("vsan"),
   @XmlEnumValue("vdp")
   VDP("vdp");

   private final String value;

   private DistributedVirtualSwitchHostInfrastructureTrafficClass(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static DistributedVirtualSwitchHostInfrastructureTrafficClass fromValue(String var0) {
      DistributedVirtualSwitchHostInfrastructureTrafficClass[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         DistributedVirtualSwitchHostInfrastructureTrafficClass var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
