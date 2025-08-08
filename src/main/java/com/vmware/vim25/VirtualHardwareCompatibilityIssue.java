package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualHardwareCompatibilityIssue"
)
@XmlSeeAlso({WakeOnLanNotSupported.class, MemorySizeNotRecommended.class, StorageVmotionIncompatible.class, NumVirtualCpusNotSupported.class, FeatureRequirementsNotMet.class, NumVirtualCoresPerSocketNotSupported.class, CpuIncompatible.class, NotEnoughCpus.class, MemorySizeNotSupported.class, DiskNotSupported.class, VirtualHardwareVersionNotSupported.class, DrsVmotionIncompatibleFault.class, MemorySizeNotSupportedByDatastore.class, DeviceNotSupported.class})
public class VirtualHardwareCompatibilityIssue extends VmConfigFault {
}
