package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestOperationsFault"
)
@XmlSeeAlso({GuestPermissionDenied.class, InvalidGuestLogin.class, GuestComponentsOutOfDate.class, TooManyGuestLogons.class, OperationNotSupportedByGuest.class, OperationDisabledByGuest.class, GuestAuthenticationChallenge.class, GuestProcessNotFound.class, GuestMultipleMappings.class, GuestOperationsUnavailable.class, GuestRegistryFault.class})
public class GuestOperationsFault extends VimFault {
}
