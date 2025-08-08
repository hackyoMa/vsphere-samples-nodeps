package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LoginByTokenRequestType",
   propOrder = {"_this", "locale"}
)
public class LoginByTokenRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected String locale;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getLocale() {
      return this.locale;
   }

   public void setLocale(String var1) {
      this.locale = var1;
   }
}
