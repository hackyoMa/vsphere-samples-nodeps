package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmFaultToleranceIssue"
)
@XmlSeeAlso({SecondaryVmAlreadyEnabled.class, VmFaultToleranceOpIssuesList.class, CannotChangeHaSettingsForFtSecondary.class, VmFaultToleranceConfigIssueWrapper.class, VmFaultToleranceInvalidFileBacking.class, NoHostSuitableForFtSecondary.class, VmFaultToleranceConfigIssue.class, FaultTolerancePrimaryPowerOnNotAttempted.class, FtIssuesOnHost.class, CannotComputeFTCompatibleHosts.class, CannotChangeDrsBehaviorForFtSecondary.class, InvalidOperationOnSecondaryVm.class, IncompatibleHostForFtSecondary.class, NotSupportedDeviceForFT.class, SecondaryVmAlreadyDisabled.class, FaultToleranceNotLicensed.class, HostIncompatibleForFaultTolerance.class, SecondaryVmAlreadyRegistered.class, PowerOnFtSecondaryFailed.class, SecondaryVmNotRegistered.class})
public class VmFaultToleranceIssue extends VimFault {
}
