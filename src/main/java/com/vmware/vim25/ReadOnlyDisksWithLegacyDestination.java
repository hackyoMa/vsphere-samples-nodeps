package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReadOnlyDisksWithLegacyDestination",
   propOrder = {"roDiskCount", "timeoutDanger"}
)
public class ReadOnlyDisksWithLegacyDestination extends MigrationFault {
   protected int roDiskCount;
   protected boolean timeoutDanger;

   public int getRoDiskCount() {
      return this.roDiskCount;
   }

   public void setRoDiskCount(int var1) {
      this.roDiskCount = var1;
   }

   public boolean isTimeoutDanger() {
      return this.timeoutDanger;
   }

   public void setTimeoutDanger(boolean var1) {
      this.timeoutDanger = var1;
   }
}
