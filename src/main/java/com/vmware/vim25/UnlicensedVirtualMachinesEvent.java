package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UnlicensedVirtualMachinesEvent",
   propOrder = {"unlicensed", "available"}
)
public class UnlicensedVirtualMachinesEvent extends LicenseEvent {
   protected int unlicensed;
   protected int available;

   public int getUnlicensed() {
      return this.unlicensed;
   }

   public void setUnlicensed(int var1) {
      this.unlicensed = var1;
   }

   public int getAvailable() {
      return this.available;
   }

   public void setAvailable(int var1) {
      this.available = var1;
   }
}
