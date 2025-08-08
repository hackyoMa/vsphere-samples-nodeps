package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfExport"
)
@XmlSeeAlso({OvfExportFailed.class, OvfDuplicatedPropertyIdExport.class, ConnectedIso.class, OvfDuplicatedPropertyIdImport.class, OvfPropertyExport.class, OvfPropertyNetworkExport.class, OvfHardwareExport.class})
public class OvfExport extends OvfFault {
}
