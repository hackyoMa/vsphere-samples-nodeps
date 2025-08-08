package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CryptoManagerKmipServerCertInfo",
   propOrder = {"certificate", "certInfo", "clientTrustServer"}
)
public class CryptoManagerKmipServerCertInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String certificate;
   protected CryptoManagerKmipCertificateInfo certInfo;
   protected Boolean clientTrustServer;

   public String getCertificate() {
      return this.certificate;
   }

   public void setCertificate(String var1) {
      this.certificate = var1;
   }

   public CryptoManagerKmipCertificateInfo getCertInfo() {
      return this.certInfo;
   }

   public void setCertInfo(CryptoManagerKmipCertificateInfo var1) {
      this.certInfo = var1;
   }

   public Boolean isClientTrustServer() {
      return this.clientTrustServer;
   }

   public void setClientTrustServer(Boolean var1) {
      this.clientTrustServer = var1;
   }
}
