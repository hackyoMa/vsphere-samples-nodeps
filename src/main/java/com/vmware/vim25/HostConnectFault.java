package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostConnectFault"
)
@XmlSeeAlso({CannotAddHostWithFTVmToDifferentCluster.class, SSLVerifyFault.class, CannotAddHostWithFTVmAsStandalone.class, TooManyHosts.class, SSLDisabledFault.class, ReadHostResourcePoolTreeFailed.class, AlreadyConnected.class, CannotAddHostWithFTVmToNonHACluster.class, NoHost.class, AgentInstallFailed.class, MultipleCertificatesVerifyFault.class, AlreadyBeingManaged.class, GatewayConnectFault.class, NotSupportedHost.class, NoPermissionOnHost.class})
public class HostConnectFault extends VimFault {
}
