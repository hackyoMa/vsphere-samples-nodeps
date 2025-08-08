package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfDuplicatedElementBoundary",
   propOrder = {"boundary"}
)
public class OvfDuplicatedElementBoundary extends OvfElement {
   @XmlElement(
      required = true
   )
   protected String boundary;

   public String getBoundary() {
      return this.boundary;
   }

   public void setBoundary(String var1) {
      this.boundary = var1;
   }
}
