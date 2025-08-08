package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfInvalidValue",
   propOrder = {"value"}
)
@XmlSeeAlso({OvfInvalidValueFormatMalformed.class, OvfInvalidValueEmpty.class, OvfInvalidValueReference.class, OvfInvalidValueConfiguration.class})
public class OvfInvalidValue extends OvfAttribute {
   @XmlElement(
      required = true
   )
   protected String value;

   public String getValue() {
      return this.value;
   }

   public void setValue(String var1) {
      this.value = var1;
   }
}
