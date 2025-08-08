package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HttpNfcLeaseDeviceUrl",
   propOrder = {"key", "importKey", "url", "sslThumbprint", "disk", "targetId", "datastoreKey", "fileSize"}
)
public class HttpNfcLeaseDeviceUrl extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String key;
   @XmlElement(
      required = true
   )
   protected String importKey;
   @XmlElement(
      required = true
   )
   protected String url;
   @XmlElement(
      required = true
   )
   protected String sslThumbprint;
   protected Boolean disk;
   protected String targetId;
   protected String datastoreKey;
   protected Long fileSize;

   public String getKey() {
      return this.key;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public String getImportKey() {
      return this.importKey;
   }

   public void setImportKey(String var1) {
      this.importKey = var1;
   }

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

   public Boolean isDisk() {
      return this.disk;
   }

   public void setDisk(Boolean var1) {
      this.disk = var1;
   }

   public String getTargetId() {
      return this.targetId;
   }

   public void setTargetId(String var1) {
      this.targetId = var1;
   }

   public String getDatastoreKey() {
      return this.datastoreKey;
   }

   public void setDatastoreKey(String var1) {
      this.datastoreKey = var1;
   }

   public Long getFileSize() {
      return this.fileSize;
   }

   public void setFileSize(Long var1) {
      this.fileSize = var1;
   }
}
