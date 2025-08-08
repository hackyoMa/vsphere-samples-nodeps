package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmwareDistributedVirtualSwitchVlanSpec"
)
@XmlSeeAlso({VmwareDistributedVirtualSwitchPvlanSpec.class, VmwareDistributedVirtualSwitchVlanIdSpec.class, VmwareDistributedVirtualSwitchTrunkVlanSpec.class})
public class VmwareDistributedVirtualSwitchVlanSpec extends InheritablePolicy {
}
