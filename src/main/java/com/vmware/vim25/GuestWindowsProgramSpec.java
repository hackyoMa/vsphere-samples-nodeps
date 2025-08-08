package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestWindowsProgramSpec",
   propOrder = {"startMinimized"}
)
public class GuestWindowsProgramSpec extends GuestProgramSpec {
   protected boolean startMinimized;

   public boolean isStartMinimized() {
      return this.startMinimized;
   }

   public void setStartMinimized(boolean var1) {
      this.startMinimized = var1;
   }
}
