package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "FaultsByVM",
   propOrder = {"vm", "faults"}
)
public class FaultsByVM extends DynamicData {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference vm;
   protected List<LocalizedMethodFault> faults;

   public ManagedObjectReference getVm() {
      return this.vm;
   }

   public void setVm(ManagedObjectReference var1) {
      this.vm = var1;
   }

   public List<LocalizedMethodFault> getFaults() {
      if (this.faults == null) {
         this.faults = new ArrayList();
      }

      return this.faults;
   }
}
