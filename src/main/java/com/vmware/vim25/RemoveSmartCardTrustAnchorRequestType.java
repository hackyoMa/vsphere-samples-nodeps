package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RemoveSmartCardTrustAnchorRequestType",
   propOrder = {"_this", "issuer", "serial"}
)
public class RemoveSmartCardTrustAnchorRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String issuer;
   @XmlElement(
      required = true
   )
   protected String serial;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getIssuer() {
      return this.issuer;
   }

   public void setIssuer(String var1) {
      this.issuer = var1;
   }

   public String getSerial() {
      return this.serial;
   }

   public void setSerial(String var1) {
      this.serial = var1;
   }
}
