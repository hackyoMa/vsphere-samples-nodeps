package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ComplianceLocator",
   propOrder = {"expressionName", "applyPath"}
)
public class ComplianceLocator extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String expressionName;
   @XmlElement(
      required = true
   )
   protected ProfilePropertyPath applyPath;

   public String getExpressionName() {
      return this.expressionName;
   }

   public void setExpressionName(String var1) {
      this.expressionName = var1;
   }

   public ProfilePropertyPath getApplyPath() {
      return this.applyPath;
   }

   public void setApplyPath(ProfilePropertyPath var1) {
      this.applyPath = var1;
   }
}
