package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VirtualDeviceBackingInfo"
)
@XmlSeeAlso({VirtualEthernetCardDistributedVirtualPortBackingInfo.class, VirtualDevicePipeBackingInfo.class, VirtualDeviceURIBackingInfo.class, VirtualPCIPassthroughPluginBackingInfo.class, VirtualSriovEthernetCardSriovBackingInfo.class, VirtualEthernetCardOpaqueNetworkBackingInfo.class, VirtualDeviceRemoteDeviceBackingInfo.class, VirtualDeviceDeviceBackingInfo.class, VirtualDeviceFileBackingInfo.class, VirtualSerialPortThinPrintBackingInfo.class})
public class VirtualDeviceBackingInfo extends DynamicData {
}
