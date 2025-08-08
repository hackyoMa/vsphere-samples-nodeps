package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfElement",
   propOrder = {"name"}
)
@XmlSeeAlso({OvfDuplicateElement.class, OvfUnexpectedElement.class, OvfElementInvalidValue.class, OvfWrongElement.class, OvfDuplicatedElementBoundary.class, OvfMissingElement.class})
public class OvfElement extends OvfInvalidPackage {
   @XmlElement(
      required = true
   )
   protected String name;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }
}
