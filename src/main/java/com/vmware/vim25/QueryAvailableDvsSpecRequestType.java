package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "QueryAvailableDvsSpecRequestType",
   propOrder = {"_this", "recommended"}
)
public class QueryAvailableDvsSpecRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected Boolean recommended;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public Boolean isRecommended() {
      return this.recommended;
   }

   public void setRecommended(Boolean var1) {
      this.recommended = var1;
   }
}
