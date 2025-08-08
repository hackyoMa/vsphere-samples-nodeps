package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfFault"
)
@XmlSeeAlso({OvfUnsupportedPackage.class, OvfConsumerCallbackFault.class, OvfImport.class, OvfExport.class, OvfInvalidPackage.class, OvfSystemFault.class})
public class OvfFault extends VimFault {
}
