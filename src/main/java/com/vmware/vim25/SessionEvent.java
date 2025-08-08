package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SessionEvent"
)
@XmlSeeAlso({BadUsernameSessionEvent.class, UserLogoutSessionEvent.class, GlobalMessageChangedEvent.class, ServerStartedSessionEvent.class, SessionTerminatedEvent.class, AlreadyAuthenticatedSessionEvent.class, NoAccessUserEvent.class, UserLoginSessionEvent.class})
public class SessionEvent extends Event {
}
