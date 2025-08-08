package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InvalidState"
)
@XmlSeeAlso({EncryptionKeyRequired.class, OvfConsumerPowerOnFault.class, NoActiveHostInCluster.class, QuestionPending.class, MksConnectionLimitReached.class, InvalidPowerState.class, VmPowerOnDisabled.class, CannotPowerOffVmInCluster.class, InvalidHostState.class, InvalidVmState.class, InvalidDatastoreState.class})
public class InvalidState extends VimFault {
}
