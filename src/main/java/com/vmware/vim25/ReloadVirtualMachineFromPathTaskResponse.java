package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "",
   propOrder = {"returnval"}
)
@XmlRootElement(
   name = "reloadVirtualMachineFromPath_TaskResponse"
)
public class ReloadVirtualMachineFromPathTaskResponse {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference returnval;

   public ManagedObjectReference getReturnval() {
      return this.returnval;
   }

   public void setReturnval(ManagedObjectReference var1) {
      this.returnval = var1;
   }
}
