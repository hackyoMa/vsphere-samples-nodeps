package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "EvaluationLicenseSource",
   propOrder = {"remainingHours"}
)
public class EvaluationLicenseSource extends LicenseSource {
   protected Long remainingHours;

   public Long getRemainingHours() {
      return this.remainingHours;
   }

   public void setRemainingHours(Long var1) {
      this.remainingHours = var1;
   }
}
