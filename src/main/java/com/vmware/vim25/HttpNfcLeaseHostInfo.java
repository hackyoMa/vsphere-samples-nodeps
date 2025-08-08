package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HttpNfcLeaseHostInfo",
   propOrder = {"url", "sslThumbprint"}
)
public class HttpNfcLeaseHostInfo extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String url;
   @XmlElement(
      required = true
   )
   protected String sslThumbprint;

   public String getUrl() {
      return this.url;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }

   public String getSslThumbprint() {
      return this.sslThumbprint;
   }

   public void setSslThumbprint(String var1) {
      this.sslThumbprint = var1;
   }
}
