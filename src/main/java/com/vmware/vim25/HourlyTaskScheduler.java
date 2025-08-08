package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HourlyTaskScheduler",
   propOrder = {"minute"}
)
@XmlSeeAlso({DailyTaskScheduler.class})
public class HourlyTaskScheduler extends RecurrentTaskScheduler {
   protected int minute;

   public int getMinute() {
      return this.minute;
   }

   public void setMinute(int var1) {
      this.minute = var1;
   }
}
