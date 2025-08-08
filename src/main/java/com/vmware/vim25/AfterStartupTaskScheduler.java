package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AfterStartupTaskScheduler",
   propOrder = {"minute"}
)
public class AfterStartupTaskScheduler extends TaskScheduler {
   protected int minute;

   public int getMinute() {
      return this.minute;
   }

   public void setMinute(int var1) {
      this.minute = var1;
   }
}
