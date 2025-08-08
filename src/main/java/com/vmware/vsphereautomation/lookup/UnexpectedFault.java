package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UnexpectedFault",
   propOrder = {"faultName", "fault"}
)
public class UnexpectedFault extends RuntimeFault {
   @XmlElement(
      required = true
   )
   protected String faultName;
   protected LocalizedMethodFault fault;

   public String getFaultName() {
      return this.faultName;
   }

   public void setFaultName(String var1) {
      this.faultName = var1;
   }

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
