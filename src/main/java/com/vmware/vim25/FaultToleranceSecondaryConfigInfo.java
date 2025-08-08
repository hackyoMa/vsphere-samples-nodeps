package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FaultToleranceSecondaryConfigInfo",
   propOrder = {"primaryVM"}
)
public class FaultToleranceSecondaryConfigInfo extends FaultToleranceConfigInfo {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference primaryVM;

   public ManagedObjectReference getPrimaryVM() {
      return this.primaryVM;
   }

   public void setPrimaryVM(ManagedObjectReference var1) {
      this.primaryVM = var1;
   }
}
