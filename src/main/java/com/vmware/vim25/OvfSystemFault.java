package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfSystemFault"
)
@XmlSeeAlso({OvfUnsupportedDeviceBackingOption.class, OvfToXmlUnsupportedElement.class, OvfUnknownEntity.class, OvfUnknownDevice.class, OvfInternalError.class, OvfHostValueNotParsed.class, OvfUnsupportedDeviceBackingInfo.class, OvfDiskMappingNotFound.class})
public class OvfSystemFault extends OvfFault {
}
