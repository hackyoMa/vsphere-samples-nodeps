package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CryptoManagerKmipServerStatus",
   propOrder = {"name", "status", "connectionStatus", "certInfo", "clientTrustServer", "serverTrustClient"}
)
public class CryptoManagerKmipServerStatus extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String name;
   @XmlElement(
      required = true
   )
   protected ManagedEntityStatus status;
   @XmlElement(
      required = true
   )
   protected String connectionStatus;
   protected CryptoManagerKmipCertificateInfo certInfo;
   protected Boolean clientTrustServer;
   protected Boolean serverTrustClient;

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public ManagedEntityStatus getStatus() {
      return this.status;
   }

   public void setStatus(ManagedEntityStatus var1) {
      this.status = var1;
   }

   public String getConnectionStatus() {
      return this.connectionStatus;
   }

   public void setConnectionStatus(String var1) {
      this.connectionStatus = var1;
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

   public Boolean isServerTrustClient() {
      return this.serverTrustClient;
   }

   public void setServerTrustClient(Boolean var1) {
      this.serverTrustClient = var1;
   }
}
