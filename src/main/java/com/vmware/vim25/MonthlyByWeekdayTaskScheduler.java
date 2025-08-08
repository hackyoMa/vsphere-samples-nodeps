package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MonthlyByWeekdayTaskScheduler",
   propOrder = {"offset", "weekday"}
)
public class MonthlyByWeekdayTaskScheduler extends MonthlyTaskScheduler {
   @XmlElement(
      required = true
   )
   protected WeekOfMonth offset;
   @XmlElement(
      required = true
   )
   protected DayOfWeek weekday;

   public WeekOfMonth getOffset() {
      return this.offset;
   }

   public void setOffset(WeekOfMonth var1) {
      this.offset = var1;
   }

   public DayOfWeek getWeekday() {
      return this.weekday;
   }

   public void setWeekday(DayOfWeek var1) {
      this.weekday = var1;
   }
}
