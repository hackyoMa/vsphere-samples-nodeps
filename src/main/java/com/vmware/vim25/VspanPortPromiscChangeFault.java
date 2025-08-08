package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VspanPortPromiscChangeFault",
   propOrder = {"portKey"}
)
public class VspanPortPromiscChangeFault extends DvsFault {
   @XmlElement(
      required = true
   )
   protected String portKey;

   public String getPortKey() {
      return this.portKey;
   }

   public void setPortKey(String var1) {
      this.portKey = var1;
   }
}
