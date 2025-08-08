package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SecondaryVmAlreadyDisabled",
   propOrder = {"instanceUuid"}
)
public class SecondaryVmAlreadyDisabled extends VmFaultToleranceIssue {
   @XmlElement(
      required = true
   )
   protected String instanceUuid;

   public String getInstanceUuid() {
      return this.instanceUuid;
   }

   public void setInstanceUuid(String var1) {
      this.instanceUuid = var1;
   }
}
