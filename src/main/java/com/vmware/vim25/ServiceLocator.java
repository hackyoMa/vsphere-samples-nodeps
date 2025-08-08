package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ServiceLocator",
   propOrder = {"instanceUuid", "url", "credential", "sslThumbprint"}
)
public class ServiceLocator extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String instanceUuid;
   @XmlElement(
      required = true
   )
   protected String url;
   @XmlElement(
      required = true
   )
   protected ServiceLocatorCredential credential;
   protected String sslThumbprint;

   public String getInstanceUuid() {
      return this.instanceUuid;
   }

   public void setInstanceUuid(String var1) {
      this.instanceUuid = var1;
   }

   public String getUrl() {
      return this.url;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }

   public ServiceLocatorCredential getCredential() {
      return this.credential;
   }

   public void setCredential(ServiceLocatorCredential var1) {
      this.credential = var1;
   }

   public String getSslThumbprint() {
      return this.sslThumbprint;
   }

   public void setSslThumbprint(String var1) {
      this.sslThumbprint = var1;
   }
}
