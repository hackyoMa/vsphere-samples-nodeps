package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CreateDefaultProfileRequestType",
   propOrder = {"_this", "profileType", "profileTypeName", "profile"}
)
public class CreateDefaultProfileRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String profileType;
   protected String profileTypeName;
   protected ManagedObjectReference profile;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getProfileType() {
      return this.profileType;
   }

   public void setProfileType(String var1) {
      this.profileType = var1;
   }

   public String getProfileTypeName() {
      return this.profileTypeName;
   }

   public void setProfileTypeName(String var1) {
      this.profileTypeName = var1;
   }

   public ManagedObjectReference getProfile() {
      return this.profile;
   }

   public void setProfile(ManagedObjectReference var1) {
      this.profile = var1;
   }
}
