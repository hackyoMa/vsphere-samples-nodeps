package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MacRange",
   propOrder = {"address", "mask"}
)
public class MacRange extends MacAddress {
   @XmlElement(
      required = true
   )
   protected String address;
   @XmlElement(
      required = true
   )
   protected String mask;

   public String getAddress() {
      return this.address;
   }

   public void setAddress(String var1) {
      this.address = var1;
   }

   public String getMask() {
      return this.mask;
   }

   public void setMask(String var1) {
      this.mask = var1;
   }
}
