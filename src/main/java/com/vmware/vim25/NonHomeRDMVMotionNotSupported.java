package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "NonHomeRDMVMotionNotSupported",
   propOrder = {"device"}
)
public class NonHomeRDMVMotionNotSupported extends MigrationFeatureNotSupported {
   @XmlElement(
      required = true
   )
   protected String device;

   public String getDevice() {
      return this.device;
   }

   public void setDevice(String var1) {
      this.device = var1;
   }
}
