package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VmVnicPoolReservationViolationClearEvent",
   propOrder = {"vmVnicResourcePoolKey", "vmVnicResourcePoolName"}
)
public class VmVnicPoolReservationViolationClearEvent extends DvsEvent {
   @XmlElement(
      required = true
   )
   protected String vmVnicResourcePoolKey;
   protected String vmVnicResourcePoolName;

   public String getVmVnicResourcePoolKey() {
      return this.vmVnicResourcePoolKey;
   }

   public void setVmVnicResourcePoolKey(String var1) {
      this.vmVnicResourcePoolKey = var1;
   }

   public String getVmVnicResourcePoolName() {
      return this.vmVnicResourcePoolName;
   }

   public void setVmVnicResourcePoolName(String var1) {
      this.vmVnicResourcePoolName = var1;
   }
}
