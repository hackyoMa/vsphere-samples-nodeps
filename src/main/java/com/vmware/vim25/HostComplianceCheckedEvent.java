package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostComplianceCheckedEvent",
   propOrder = {"profile"}
)
public class HostComplianceCheckedEvent extends HostEvent {
   @XmlElement(
      required = true
   )
   protected ProfileEventArgument profile;

   public ProfileEventArgument getProfile() {
      return this.profile;
   }

   public void setProfile(ProfileEventArgument var1) {
      this.profile = var1;
   }
}
