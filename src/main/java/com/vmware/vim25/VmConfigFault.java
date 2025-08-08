package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmConfigFault"
)
@XmlSeeAlso({CpuHotPlugNotSupported.class, VAppNotRunning.class, FaultToleranceCannotEditMem.class, MemoryHotPlugNotSupported.class, RuleViolation.class, EightHostLimitViolated.class, NumVirtualCpusIncompatible.class, VFlashCacheHotConfigNotSupported.class, VmConfigIncompatibleForRecordReplay.class, QuarantineModeFault.class, NoCompatibleHardAffinityHost.class, VFlashModuleNotSupported.class, NoCompatibleSoftAffinityHost.class, VmHostAffinityRuleViolation.class, CannotUseNetwork.class, OvfConsumerValidationFault.class, UnsupportedVmxLocation.class, CannotDisableSnapshot.class, SoftRuleVioCorrectionDisallowed.class, GenericVmConfigFault.class, LargeRDMNotSupportedOnDatastore.class, InvalidFormat.class, UnsupportedDatastore.class, RDMNotSupportedOnDatastore.class, VmConfigIncompatibleForFaultTolerance.class, DeltaDiskFormatNotSupported.class, CannotAccessVmComponent.class, VAppPropertyFault.class, VirtualHardwareCompatibilityIssue.class, InvalidVmConfig.class, SoftRuleVioCorrectionImpact.class})
public class VmConfigFault extends VimFault {
}
