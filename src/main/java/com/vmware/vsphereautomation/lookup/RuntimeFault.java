package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RuntimeFault"
)
@XmlSeeAlso({UnexpectedFault.class, ManagedObjectNotFound.class, RequestCanceled.class, NotEnoughLicenses.class, SecurityError.class, HostCommunication.class, NotSupported.class, SystemError.class, InvalidArgument.class, NotImplemented.class, InvalidRequest.class})
public class RuntimeFault extends MethodFault {
}
