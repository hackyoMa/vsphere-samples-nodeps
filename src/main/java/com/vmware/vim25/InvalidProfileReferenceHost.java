package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InvalidProfileReferenceHost",
   propOrder = {"reason", "host", "profile", "profileName"}
)
public class InvalidProfileReferenceHost extends RuntimeFault {
   protected String reason;
   protected ManagedObjectReference host;
   protected ManagedObjectReference profile;
   protected String profileName;

   public String getReason() {
      return this.reason;
   }

   public void setReason(String var1) {
      this.reason = var1;
   }

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }

   public ManagedObjectReference getProfile() {
      return this.profile;
   }

   public void setProfile(ManagedObjectReference var1) {
      this.profile = var1;
   }

   public String getProfileName() {
      return this.profileName;
   }

   public void setProfileName(String var1) {
      this.profileName = var1;
   }
}
