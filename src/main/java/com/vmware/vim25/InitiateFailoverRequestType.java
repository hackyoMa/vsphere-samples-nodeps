package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "initiateFailoverRequestType",
   propOrder = {"_this", "planned"}
)
public class InitiateFailoverRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected boolean planned;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public boolean isPlanned() {
      return this.planned;
   }

   public void setPlanned(boolean var1) {
      this.planned = var1;
   }
}
