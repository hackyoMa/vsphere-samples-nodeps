package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RetrieveKmipServerCertRequestType",
   propOrder = {"_this", "keyProvider", "server"}
)
public class RetrieveKmipServerCertRequestType {
   @XmlElement(
      required = true
   )
   protected ManagedObjectReference _this;
   @XmlElement(
      required = true
   )
   protected KeyProviderId keyProvider;
   @XmlElement(
      required = true
   )
   protected KmipServerInfo server;

   public ManagedObjectReference getThis() {
      return this._this;
   }

   public void setThis(ManagedObjectReference var1) {
      this._this = var1;
   }

   public KeyProviderId getKeyProvider() {
      return this.keyProvider;
   }

   public void setKeyProvider(KeyProviderId var1) {
      this.keyProvider = var1;
   }

   public KmipServerInfo getServer() {
      return this.server;
   }

   public void setServer(KmipServerInfo var1) {
      this.server = var1;
   }
}
