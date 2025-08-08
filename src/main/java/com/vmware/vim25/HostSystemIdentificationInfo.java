package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HostSystemIdentificationInfo",
   propOrder = {"identifierValue", "identifierType"}
)
public class HostSystemIdentificationInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String identifierValue;
   @XmlElement(
      required = true
   )
   protected ElementDescription identifierType;

   public String getIdentifierValue() {
      return this.identifierValue;
   }

   public void setIdentifierValue(String var1) {
      this.identifierValue = var1;
   }

   public ElementDescription getIdentifierType() {
      return this.identifierType;
   }

   public void setIdentifierType(ElementDescription var1) {
      this.identifierType = var1;
   }
}
