package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VspanPortgroupPromiscChangeFault",
   propOrder = {"portgroupName"}
)
public class VspanPortgroupPromiscChangeFault extends DvsFault {
   @XmlElement(
      required = true
   )
   protected String portgroupName;

   public String getPortgroupName() {
      return this.portgroupName;
   }

   public void setPortgroupName(String var1) {
      this.portgroupName = var1;
   }
}
