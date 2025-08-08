package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "WeeklyTaskScheduler",
   propOrder = {"sunday", "monday", "tuesday", "wednesday", "thursday", "friday", "saturday"}
)
public class WeeklyTaskScheduler extends DailyTaskScheduler {
   protected boolean sunday;
   protected boolean monday;
   protected boolean tuesday;
   protected boolean wednesday;
   protected boolean thursday;
   protected boolean friday;
   protected boolean saturday;

   public boolean isSunday() {
      return this.sunday;
   }

   public void setSunday(boolean var1) {
      this.sunday = var1;
   }

   public boolean isMonday() {
      return this.monday;
   }

   public void setMonday(boolean var1) {
      this.monday = var1;
   }

   public boolean isTuesday() {
      return this.tuesday;
   }

   public void setTuesday(boolean var1) {
      this.tuesday = var1;
   }

   public boolean isWednesday() {
      return this.wednesday;
   }

   public void setWednesday(boolean var1) {
      this.wednesday = var1;
   }

   public boolean isThursday() {
      return this.thursday;
   }

   public void setThursday(boolean var1) {
      this.thursday = var1;
   }

   public boolean isFriday() {
      return this.friday;
   }

   public void setFriday(boolean var1) {
      this.friday = var1;
   }

   public boolean isSaturday() {
      return this.saturday;
   }

   public void setSaturday(boolean var1) {
      this.saturday = var1;
   }
}
