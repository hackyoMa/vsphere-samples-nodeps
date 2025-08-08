package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "InvalidEditionLicense",
   propOrder = {"feature"}
)
public class InvalidEditionLicense extends NotEnoughLicenses {
   @XmlElement(
      required = true
   )
   protected String feature;

   public String getFeature() {
      return this.feature;
   }

   public void setFeature(String var1) {
      this.feature = var1;
   }
}
