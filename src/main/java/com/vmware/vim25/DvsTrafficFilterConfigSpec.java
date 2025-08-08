package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "DvsTrafficFilterConfigSpec",
   propOrder = {"operation"}
)
public class DvsTrafficFilterConfigSpec extends DvsTrafficFilterConfig {
   @XmlElement(
      required = true
   )
   protected String operation;

   public String getOperation() {
      return this.operation;
   }

   public void setOperation(String var1) {
      this.operation = var1;
   }
}
