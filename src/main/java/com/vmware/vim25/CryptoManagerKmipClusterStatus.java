package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CryptoManagerKmipClusterStatus",
   propOrder = {"clusterId", "servers", "clientCertInfo"}
)
public class CryptoManagerKmipClusterStatus extends DynamicData {
   @XmlElement(
      required = true
   )
   protected KeyProviderId clusterId;
   @XmlElement(
      required = true
   )
   protected List<CryptoManagerKmipServerStatus> servers;
   protected CryptoManagerKmipCertificateInfo clientCertInfo;

   public KeyProviderId getClusterId() {
      return this.clusterId;
   }

   public void setClusterId(KeyProviderId var1) {
      this.clusterId = var1;
   }

   public List<CryptoManagerKmipServerStatus> getServers() {
      if (this.servers == null) {
         this.servers = new ArrayList();
      }

      return this.servers;
   }

   public CryptoManagerKmipCertificateInfo getClientCertInfo() {
      return this.clientCertInfo;
   }

   public void setClientCertInfo(CryptoManagerKmipCertificateInfo var1) {
      this.clientCertInfo = var1;
   }
}
