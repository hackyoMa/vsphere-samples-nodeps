package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "vslmInfrastructureObjectPolicy",
   propOrder = {"name", "backingObjectId", "profileId", "error"}
)
public class VslmInfrastructureObjectPolicy extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected String backingObjectId;
   @XmlElement(
      required = true
   )
   protected String profileId;
   protected LocalizedMethodFault error;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getBackingObjectId() {
      return this.backingObjectId;
   }

   public void setBackingObjectId(String var1) {
      this.backingObjectId = var1;
   }

   public String getProfileId() {
      return this.profileId;
   }

   public void setProfileId(String var1) {
      this.profileId = var1;
   }

   public LocalizedMethodFault getError() {
      return this.error;
   }

   public void setError(LocalizedMethodFault var1) {
      this.error = var1;
   }
}
