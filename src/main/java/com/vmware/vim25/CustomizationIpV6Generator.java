package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationIpV6Generator"
)
@XmlSeeAlso({CustomizationCustomIpV6Generator.class, CustomizationStatelessIpV6Generator.class, CustomizationUnknownIpV6Generator.class, CustomizationFixedIpV6.class, CustomizationDhcpIpV6Generator.class, CustomizationAutoIpV6Generator.class})
public class CustomizationIpV6Generator extends DynamicData {
}
