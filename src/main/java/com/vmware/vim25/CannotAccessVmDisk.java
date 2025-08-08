package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CannotAccessVmDisk",
   propOrder = {"fault"}
)
@XmlSeeAlso({RDMPointsToInaccessibleDisk.class})
public class CannotAccessVmDisk extends CannotAccessVmDevice {
   @XmlElement(
      required = true
   )
   protected LocalizedMethodFault fault;

   public LocalizedMethodFault getFault() {
      return this.fault;
   }

   public void setFault(LocalizedMethodFault var1) {
      this.fault = var1;
   }
}
