package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VsanFault"
)
@XmlSeeAlso({DuplicateVsanNetworkInterface.class, CannotReconfigureVsanWhenHaEnabled.class, CannotChangeVsanClusterUuid.class, CannotChangeVsanNodeUuid.class, CannotMoveVsanEnabledHost.class, VsanDiskFault.class})
public class VsanFault extends VimFault {
}
