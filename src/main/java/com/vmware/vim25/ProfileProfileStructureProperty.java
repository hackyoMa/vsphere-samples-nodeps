package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ProfileProfileStructureProperty",
   propOrder = {"propertyName", "array", "element"}
)
public class ProfileProfileStructureProperty extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String propertyName;
   protected boolean array;
   @XmlElement(
      required = true
   )
   protected ProfileProfileStructure element;

   public String getPropertyName() {
      return this.propertyName;
   }

   public void setPropertyName(String var1) {
      this.propertyName = var1;
   }

   public boolean isArray() {
      return this.array;
   }

   public void setArray(boolean var1) {
      this.array = var1;
   }

   public ProfileProfileStructure getElement() {
      return this.element;
   }

   public void setElement(ProfileProfileStructure var1) {
      this.element = var1;
   }
}
