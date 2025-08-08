package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "OverwriteCustomizationSpecRequestType",
   propOrder = {"_this", "item"}
)
public class OverwriteCustomizationSpecRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected CustomizationSpecItem item;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public CustomizationSpecItem getItem() {
      return this.item;
   }

   public void setItem(CustomizationSpecItem var1) {
      this.item = var1;
   }
}
