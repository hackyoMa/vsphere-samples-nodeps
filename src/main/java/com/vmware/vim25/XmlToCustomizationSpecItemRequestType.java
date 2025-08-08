package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "XmlToCustomizationSpecItemRequestType",
   propOrder = {"_this", "specItemXml"}
)
public class XmlToCustomizationSpecItemRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String specItemXml;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getSpecItemXml() {
      return this.specItemXml;
   }

   public void setSpecItemXml(String var1) {
      this.specItemXml = var1;
   }
}
