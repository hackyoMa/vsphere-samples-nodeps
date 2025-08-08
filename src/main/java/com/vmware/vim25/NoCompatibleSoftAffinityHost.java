package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NoCompatibleSoftAffinityHost",
   propOrder = {"vmName"}
)
public class NoCompatibleSoftAffinityHost extends VmConfigFault {
   @XmlElement(
      required = true
   )
   protected String vmName;

   public String getVmName() {
      return this.vmName;
   }

   public void setVmName(String var1) {
      this.vmName = var1;
   }
}
