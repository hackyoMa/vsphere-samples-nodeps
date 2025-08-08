package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ProfilePropertyPath",
   propOrder = {"profilePath", "policyId", "parameterId", "policyOptionId"}
)
public class ProfilePropertyPath extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String profilePath;
   protected String policyId;
   protected String parameterId;
   protected String policyOptionId;

   public String getProfilePath() {
      return this.profilePath;
   }

   public void setProfilePath(String var1) {
      this.profilePath = var1;
   }

   public String getPolicyId() {
      return this.policyId;
   }

   public void setPolicyId(String var1) {
      this.policyId = var1;
   }

   public String getParameterId() {
      return this.parameterId;
   }

   public void setParameterId(String var1) {
      this.parameterId = var1;
   }

   public String getPolicyOptionId() {
      return this.policyOptionId;
   }

   public void setPolicyOptionId(String var1) {
      this.policyOptionId = var1;
   }
}
