package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ComplianceFailureComplianceFailureValues",
   propOrder = {"comparisonIdentifier", "profileInstance", "hostValue", "profileValue"}
)
public class ComplianceFailureComplianceFailureValues extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String comparisonIdentifier;
   protected String profileInstance;
   protected Object hostValue;
   protected Object profileValue;

   public String getComparisonIdentifier() {
      return this.comparisonIdentifier;
   }

   public void setComparisonIdentifier(String var1) {
      this.comparisonIdentifier = var1;
   }

   public String getProfileInstance() {
      return this.profileInstance;
   }

   public void setProfileInstance(String var1) {
      this.profileInstance = var1;
   }

   public Object getHostValue() {
      return this.hostValue;
   }

   public void setHostValue(Object var1) {
      this.hostValue = var1;
   }

   public Object getProfileValue() {
      return this.profileValue;
   }

   public void setProfileValue(Object var1) {
      this.profileValue = var1;
   }
}
