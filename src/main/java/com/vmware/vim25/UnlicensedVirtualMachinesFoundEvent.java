package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UnlicensedVirtualMachinesFoundEvent",
   propOrder = {"available"}
)
public class UnlicensedVirtualMachinesFoundEvent extends LicenseEvent {
   protected int available;

   public int getAvailable() {
      return this.available;
   }

   public void setAvailable(int var1) {
      this.available = var1;
   }
}
