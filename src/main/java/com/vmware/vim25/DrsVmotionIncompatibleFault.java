package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DrsVmotionIncompatibleFault",
   propOrder = {"host"}
)
public class DrsVmotionIncompatibleFault extends VirtualHardwareCompatibilityIssue {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference host;

   public ManagedObjectReference getHost() {
      return this.host;
   }

   public void setHost(ManagedObjectReference var1) {
      this.host = var1;
   }
}
