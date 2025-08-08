package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "TooManyDisksOnLegacyHost",
   propOrder = {"diskCount", "timeoutDanger"}
)
public class TooManyDisksOnLegacyHost extends MigrationFault {
   protected int diskCount;
   protected boolean timeoutDanger;

   public int getDiskCount() {
      return this.diskCount;
   }

   public void setDiskCount(int var1) {
      this.diskCount = var1;
   }

   public boolean isTimeoutDanger() {
      return this.timeoutDanger;
   }

   public void setTimeoutDanger(boolean var1) {
      this.timeoutDanger = var1;
   }
}
