package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestAuthenticationChallenge",
   propOrder = {"serverChallenge", "sessionID"}
)
public class GuestAuthenticationChallenge extends GuestOperationsFault {
   @XmlElement(
      required = true
   )
   protected GuestAuthentication serverChallenge;
   protected long sessionID;

   public GuestAuthentication getServerChallenge() {
      return this.serverChallenge;
   }

   public void setServerChallenge(GuestAuthentication var1) {
      this.serverChallenge = var1;
   }

   public long getSessionID() {
      return this.sessionID;
   }

   public void setSessionID(long var1) {
      this.sessionID = var1;
   }
}
