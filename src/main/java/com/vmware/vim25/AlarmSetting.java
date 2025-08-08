package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AlarmSetting",
   propOrder = {"toleranceRange", "reportingFrequency"}
)
public class AlarmSetting extends DynamicData {
   protected int toleranceRange;
   protected int reportingFrequency;

   public int getToleranceRange() {
      return this.toleranceRange;
   }

   public void setToleranceRange(int var1) {
      this.toleranceRange = var1;
   }

   public int getReportingFrequency() {
      return this.reportingFrequency;
   }

   public void setReportingFrequency(int var1) {
      this.reportingFrequency = var1;
   }
}
