package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmToolsUpgradeFault"
)
@XmlSeeAlso({ToolsAlreadyUpgraded.class, ToolsUpgradeCancelled.class, ToolsImageNotAvailable.class, ToolsAutoUpgradeNotSupported.class, ToolsImageCopyFailed.class, ToolsImageSignatureCheckFailed.class})
public class VmToolsUpgradeFault extends VimFault {
}
