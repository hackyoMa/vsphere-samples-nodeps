package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "UploadClientCertRequestType",
   propOrder = {"_this", "cluster", "certificate", "privateKey"}
)
public class UploadClientCertRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected KeyProviderId cluster;
   @XmlElement(
      required = true
   )
   protected String certificate;
   @XmlElement(
      required = true
   )
   protected String privateKey;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public KeyProviderId getCluster() {
      return this.cluster;
   }

   public void setCluster(KeyProviderId var1) {
      this.cluster = var1;
   }

   public String getCertificate() {
      return this.certificate;
   }

   public void setCertificate(String var1) {
      this.certificate = var1;
   }

   public String getPrivateKey() {
      return this.privateKey;
   }

   public void setPrivateKey(String var1) {
      this.privateKey = var1;
   }
}
