package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MonthlyByDayTaskScheduler",
   propOrder = {"day"}
)
public class MonthlyByDayTaskScheduler extends MonthlyTaskScheduler {
   protected int day;

   public int getDay() {
      return this.day;
   }

   public void setDay(int var1) {
      this.day = var1;
   }
}
