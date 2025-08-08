package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GenerateCertificateSigningRequestRequestType",
   propOrder = {"_this", "useIpAddressAsCommonName"}
)
public class GenerateCertificateSigningRequestRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   protected boolean useIpAddressAsCommonName;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public boolean isUseIpAddressAsCommonName() {
      return this.useIpAddressAsCommonName;
   }

   public void setUseIpAddressAsCommonName(boolean var1) {
      this.useIpAddressAsCommonName = var1;
   }
}
