package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ComplianceFailure",
   propOrder = {"failureType", "message", "expressionName", "failureValues"}
)
public class ComplianceFailure extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String failureType;
   @XmlElement(
      required = true
   )
   protected LocalizableMessage message;
   protected String expressionName;
   protected List<ComplianceFailureComplianceFailureValues> failureValues;

   public String getFailureType() {
      return this.failureType;
   }

   public void setFailureType(String var1) {
      this.failureType = var1;
   }

   public LocalizableMessage getMessage() {
      return this.message;
   }

   public void setMessage(LocalizableMessage var1) {
      this.message = var1;
   }

   public String getExpressionName() {
      return this.expressionName;
   }

   public void setExpressionName(String var1) {
      this.expressionName = var1;
   }

   public List<ComplianceFailureComplianceFailureValues> getFailureValues() {
      if (this.failureValues == null) {
         this.failureValues = new ArrayList();
      }

      return this.failureValues;
   }
}
