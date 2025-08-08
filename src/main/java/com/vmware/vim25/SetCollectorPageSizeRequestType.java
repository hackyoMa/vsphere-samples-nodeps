package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SetCollectorPageSizeRequestType",
   propOrder = {"_this", "maxCount"}
)
public class SetCollectorPageSizeRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected int maxCount;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public int getMaxCount() {
      return this.maxCount;
   }

   public void setMaxCount(int var1) {
      this.maxCount = var1;
   }
}
