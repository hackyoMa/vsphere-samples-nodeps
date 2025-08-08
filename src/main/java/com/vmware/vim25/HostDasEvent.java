package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostDasEvent"
)
@XmlSeeAlso({HostNoAvailableNetworksEvent.class, HostMissingNetworksEvent.class, HostIsolationIpPingFailedEvent.class, HostPrimaryAgentNotShortNameEvent.class, HostNoRedundantManagementNetworkEvent.class, HostExtraNetworksEvent.class, HostNotInClusterEvent.class, HostNoHAEnabledPortGroupsEvent.class, HostShortNameInconsistentEvent.class})
public class HostDasEvent extends HostEvent {
}
