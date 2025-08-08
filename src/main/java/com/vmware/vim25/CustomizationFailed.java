package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CustomizationFailed"
)
@XmlSeeAlso({CustomizationNetworkSetupFailed.class, CustomizationSysprepFailed.class, CustomizationUnknownFailure.class, CustomizationLinuxIdentityFailed.class})
public class CustomizationFailed extends CustomizationEvent {
}
