package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualMachineBootOptionsBootableDevice"
)
@XmlSeeAlso({VirtualMachineBootOptionsBootableFloppyDevice.class, VirtualMachineBootOptionsBootableCdromDevice.class, VirtualMachineBootOptionsBootableDiskDevice.class, VirtualMachineBootOptionsBootableEthernetDevice.class})
public class VirtualMachineBootOptionsBootableDevice extends DynamicData {
}
