package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostTargetTransport"
)
@XmlSeeAlso({HostInternetScsiTargetTransport.class, HostParallelScsiTargetTransport.class, HostSerialAttachedTargetTransport.class, HostFibreChannelTargetTransport.class, HostBlockAdapterTargetTransport.class})
public class HostTargetTransport extends DynamicData {
}
