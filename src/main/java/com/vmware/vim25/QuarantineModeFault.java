package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QuarantineModeFault",
   propOrder = {"vmName", "faultType"}
)
public class QuarantineModeFault extends VmConfigFault {
   @XmlElement(
      required = true
   )
   protected String vmName;
   @XmlElement(
      required = true
   )
   protected String faultType;

   public String getVmName() {
      return this.vmName;
   }

   public void setVmName(String var1) {
      this.vmName = var1;
   }

   public String getFaultType() {
      return this.faultType;
   }

   public void setFaultType(String var1) {
      this.faultType = var1;
   }
}
