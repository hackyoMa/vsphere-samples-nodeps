package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfImport"
)
@XmlSeeAlso({OvfMappedOsId.class, OvfCpuCompatibilityCheckNotSupported.class, OvfUnsupportedDiskProvisioning.class, OvfHardwareCheck.class, OvfCpuCompatibility.class, OvfNetworkMappingNotSupported.class, OvfImportFailed.class, OvfMissingHardware.class})
public class OvfImport extends OvfFault {
}
