package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InsufficientResourcesFault"
)
@XmlSeeAlso({InsufficientGraphicsResourcesFault.class, InsufficientAgentVmsDeployed.class, InsufficientNetworkCapacity.class, VmFaultToleranceTooManyFtVcpusOnHost.class, VmFaultToleranceTooManyVMsOnHost.class, InsufficientStorageSpace.class, NumVirtualCpusExceedsLimit.class, VmSmpFaultToleranceTooManyVMsOnHost.class, InsufficientMemoryResourcesFault.class, InsufficientHostCapacityFault.class, InsufficientVFlashResourcesFault.class, InsufficientCpuResourcesFault.class, InvalidResourcePoolStructureFault.class, InsufficientNetworkResourcePoolCapacity.class, InsufficientFailoverResourcesFault.class, InsufficientStandbyResource.class})
public class InsufficientResourcesFault extends VimFault {
}
