package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UpdateHostImageAcceptanceLevelRequestType",
   propOrder = {"_this", "newAcceptanceLevel"}
)
public class UpdateHostImageAcceptanceLevelRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String newAcceptanceLevel;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getNewAcceptanceLevel() {
      return this.newAcceptanceLevel;
   }

   public void setNewAcceptanceLevel(String var1) {
      this.newAcceptanceLevel = var1;
   }
}
