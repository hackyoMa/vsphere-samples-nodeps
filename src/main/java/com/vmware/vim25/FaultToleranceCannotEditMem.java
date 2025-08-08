package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FaultToleranceCannotEditMem",
   propOrder = {"vmName", "vm"}
)
public class FaultToleranceCannotEditMem extends VmConfigFault {
   @XmlElement(
      required = true
   )
   protected String vmName;
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;

   public String getVmName() {
      return this.vmName;
   }

   public void setVmName(String var1) {
      this.vmName = var1;
   }

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }
}
