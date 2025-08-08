package com.vmware.vim25;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "HttpNfcLeaseSourceFile",
   propOrder = {"targetDeviceId", "url", "memberName", "create", "sslThumbprint", "httpHeaders", "size"}
)
public class HttpNfcLeaseSourceFile extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String targetDeviceId;
   @XmlElement(
      required = true
   )
   protected String url;
   protected String memberName;
   protected boolean create;
   protected String sslThumbprint;
   protected List<KeyValue> httpHeaders;
   protected Long size;

   public String getTargetDeviceId() {
      return this.targetDeviceId;
   }

   public void setTargetDeviceId(String var1) {
      this.targetDeviceId = var1;
   }

   public String getUrl() {
      return this.url;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }

   public String getMemberName() {
      return this.memberName;
   }

   public void setMemberName(String var1) {
      this.memberName = var1;
   }

   public boolean isCreate() {
      return this.create;
   }

   public void setCreate(boolean var1) {
      this.create = var1;
   }

   public String getSslThumbprint() {
      return this.sslThumbprint;
   }

   public void setSslThumbprint(String var1) {
      this.sslThumbprint = var1;
   }

   public List<KeyValue> getHttpHeaders() {
      if (this.httpHeaders == null) {
         this.httpHeaders = new ArrayList();
      }

      return this.httpHeaders;
   }

   public Long getSize() {
      return this.size;
   }

   public void setSize(Long var1) {
      this.size = var1;
   }
}
