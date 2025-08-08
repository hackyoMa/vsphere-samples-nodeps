package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SecondaryVmAlreadyRegistered",
   propOrder = {"instanceUuid"}
)
public class SecondaryVmAlreadyRegistered extends VmFaultToleranceIssue {
   protected String instanceUuid;

   public String getInstanceUuid() {
      return this.instanceUuid;
   }

   public void setInstanceUuid(String var1) {
      this.instanceUuid = var1;
   }
}
