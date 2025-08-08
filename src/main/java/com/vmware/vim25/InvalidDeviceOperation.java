package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InvalidDeviceOperation",
   propOrder = {"badOp", "badFileOp"}
)
public class InvalidDeviceOperation extends InvalidDeviceSpec {
   protected VirtualDeviceConfigSpecOperation badOp;
   protected VirtualDeviceConfigSpecFileOperation badFileOp;

   public VirtualDeviceConfigSpecOperation getBadOp() {
      return this.badOp;
   }

   public void setBadOp(VirtualDeviceConfigSpecOperation var1) {
      this.badOp = var1;
   }

   public VirtualDeviceConfigSpecFileOperation getBadFileOp() {
      return this.badFileOp;
   }

   public void setBadFileOp(VirtualDeviceConfigSpecFileOperation var1) {
      this.badFileOp = var1;
   }
}
