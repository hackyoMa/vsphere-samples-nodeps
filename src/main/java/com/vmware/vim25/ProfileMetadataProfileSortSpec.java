package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ProfileMetadataProfileSortSpec",
   propOrder = {"policyId", "parameter"}
)
public class ProfileMetadataProfileSortSpec extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String policyId;
   @XmlElement(
      required = true
   )
   protected String parameter;

   public String getPolicyId() {
      return this.policyId;
   }

   public void setPolicyId(String var1) {
      this.policyId = var1;
   }

   public String getParameter() {
      return this.parameter;
   }

   public void setParameter(String var1) {
      this.parameter = var1;
   }
}
