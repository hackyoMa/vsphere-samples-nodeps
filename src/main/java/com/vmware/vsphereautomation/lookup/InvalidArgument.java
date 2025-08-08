package com.vmware.vsphereautomation.lookup;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InvalidArgument",
   propOrder = {"invalidProperty"}
)
public class InvalidArgument extends RuntimeFault {
   protected String invalidProperty;

   public String getInvalidProperty() {
      return this.invalidProperty;
   }

   public void setInvalidProperty(String var1) {
      this.invalidProperty = var1;
   }
}
