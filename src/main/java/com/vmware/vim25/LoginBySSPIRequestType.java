package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "LoginBySSPIRequestType",
   propOrder = {"_this", "base64Token", "locale"}
)
public class LoginBySSPIRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String base64Token;
   protected String locale;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getBase64Token() {
      return this.base64Token;
   }

   public void setBase64Token(String var1) {
      this.base64Token = var1;
   }

   public String getLocale() {
      return this.locale;
   }

   public void setLocale(String var1) {
      this.locale = var1;
   }
}
