package com.vmware.vim25;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

@XmlType(
   name = "VirtualMachineDeviceRuntimeInfoVirtualEthernetCardRuntimeStateVmDirectPathGen2InactiveReasonVm"
)
@XmlEnum
public enum VirtualMachineDeviceRuntimeInfoVirtualEthernetCardRuntimeStateVmDirectPathGen2InactiveReasonVm {
   @XmlEnumValue("vmNptIncompatibleGuest")
   VM_NPT_INCOMPATIBLE_GUEST("vmNptIncompatibleGuest"),
   @XmlEnumValue("vmNptIncompatibleGuestDriver")
   VM_NPT_INCOMPATIBLE_GUEST_DRIVER("vmNptIncompatibleGuestDriver"),
   @XmlEnumValue("vmNptIncompatibleAdapterType")
   VM_NPT_INCOMPATIBLE_ADAPTER_TYPE("vmNptIncompatibleAdapterType"),
   @XmlEnumValue("vmNptDisabledOrDisconnectedAdapter")
   VM_NPT_DISABLED_OR_DISCONNECTED_ADAPTER("vmNptDisabledOrDisconnectedAdapter"),
   @XmlEnumValue("vmNptIncompatibleAdapterFeatures")
   VM_NPT_INCOMPATIBLE_ADAPTER_FEATURES("vmNptIncompatibleAdapterFeatures"),
   @XmlEnumValue("vmNptIncompatibleBackingType")
   VM_NPT_INCOMPATIBLE_BACKING_TYPE("vmNptIncompatibleBackingType"),
   @XmlEnumValue("vmNptInsufficientMemoryReservation")
   VM_NPT_INSUFFICIENT_MEMORY_RESERVATION("vmNptInsufficientMemoryReservation"),
   @XmlEnumValue("vmNptFaultToleranceOrRecordReplayConfigured")
   VM_NPT_FAULT_TOLERANCE_OR_RECORD_REPLAY_CONFIGURED("vmNptFaultToleranceOrRecordReplayConfigured"),
   @XmlEnumValue("vmNptConflictingIOChainConfigured")
   VM_NPT_CONFLICTING_IO_CHAIN_CONFIGURED("vmNptConflictingIOChainConfigured"),
   @XmlEnumValue("vmNptMonitorBlocks")
   VM_NPT_MONITOR_BLOCKS("vmNptMonitorBlocks"),
   @XmlEnumValue("vmNptConflictingOperationInProgress")
   VM_NPT_CONFLICTING_OPERATION_IN_PROGRESS("vmNptConflictingOperationInProgress"),
   @XmlEnumValue("vmNptRuntimeError")
   VM_NPT_RUNTIME_ERROR("vmNptRuntimeError"),
   @XmlEnumValue("vmNptOutOfIntrVector")
   VM_NPT_OUT_OF_INTR_VECTOR("vmNptOutOfIntrVector"),
   @XmlEnumValue("vmNptVMCIActive")
   VM_NPT_VMCI_ACTIVE("vmNptVMCIActive");

   private final String value;

   private VirtualMachineDeviceRuntimeInfoVirtualEthernetCardRuntimeStateVmDirectPathGen2InactiveReasonVm(String var3) {
      this.value = var3;
   }

   public String value() {
      return this.value;
   }

   public static VirtualMachineDeviceRuntimeInfoVirtualEthernetCardRuntimeStateVmDirectPathGen2InactiveReasonVm fromValue(String var0) {
      VirtualMachineDeviceRuntimeInfoVirtualEthernetCardRuntimeStateVmDirectPathGen2InactiveReasonVm[] var1 = values();
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         VirtualMachineDeviceRuntimeInfoVirtualEthernetCardRuntimeStateVmDirectPathGen2InactiveReasonVm var4 = var1[var3];
         if (var4.value.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException(var0);
   }
}
