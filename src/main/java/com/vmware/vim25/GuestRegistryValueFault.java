package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GuestRegistryValueFault",
   propOrder = {"keyName", "valueName"}
)
@XmlSeeAlso({GuestRegistryValueNotFound.class})
public class GuestRegistryValueFault extends GuestRegistryFault {
   @XmlElement(
      required = true
   )
   protected String keyName;
   @XmlElement(
      required = true
   )
   protected String valueName;

   public String getKeyName() {
      return this.keyName;
   }

   public void setKeyName(String var1) {
      this.keyName = var1;
   }

   public String getValueName() {
      return this.valueName;
   }

   public void setValueName(String var1) {
      this.valueName = var1;
   }
}
