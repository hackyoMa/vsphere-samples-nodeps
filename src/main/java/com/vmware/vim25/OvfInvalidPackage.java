package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OvfInvalidPackage",
   propOrder = {"lineNumber"}
)
@XmlSeeAlso({OvfXmlFormat.class, OvfWrongNamespace.class, OvfConstraint.class, OvfElement.class, OvfProperty.class, OvfAttribute.class})
public class OvfInvalidPackage extends OvfFault {
   protected int lineNumber;

   public int getLineNumber() {
      return this.lineNumber;
   }

   public void setLineNumber(int var1) {
      this.lineNumber = var1;
   }
}
