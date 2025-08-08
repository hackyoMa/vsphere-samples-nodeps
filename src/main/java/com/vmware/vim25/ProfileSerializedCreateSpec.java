package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ProfileSerializedCreateSpec",
   propOrder = {"profileConfigString"}
)
@XmlSeeAlso({HostProfileSerializedHostProfileSpec.class})
public class ProfileSerializedCreateSpec extends ProfileCreateSpec {
   @XmlElement(
      required = true
   )
   protected String profileConfigString;

   public String getProfileConfigString() {
      return this.profileConfigString;
   }

   public void setProfileConfigString(String var1) {
      this.profileConfigString = var1;
   }
}
