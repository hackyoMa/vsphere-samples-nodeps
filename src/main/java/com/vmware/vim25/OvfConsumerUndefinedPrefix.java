package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfConsumerUndefinedPrefix",
   propOrder = {"prefix"}
)
public class OvfConsumerUndefinedPrefix extends OvfConsumerCallbackFault {
   @XmlElement(
      required = true
   )
   protected String prefix;

   public String getPrefix() {
      return this.prefix;
   }

   public void setPrefix(String var1) {
      this.prefix = var1;
   }
}
