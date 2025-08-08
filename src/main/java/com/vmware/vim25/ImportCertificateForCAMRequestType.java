package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ImportCertificateForCAMRequestType",
   propOrder = {"_this", "certPath", "camServer"}
)
public class ImportCertificateForCAMRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected String certPath;
   @XmlElement(
      required = true
   )
   protected String camServer;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public String getCertPath() {
      return this.certPath;
   }

   public void setCertPath(String var1) {
      this.certPath = var1;
   }

   public String getCamServer() {
      return this.camServer;
   }

   public void setCamServer(String var1) {
      this.camServer = var1;
   }
}
