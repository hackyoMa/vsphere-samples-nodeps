package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VimVasaProvider",
   propOrder = {"uid", "url", "name", "selfSignedCertificate"}
)
public class VimVasaProvider extends DynamicData {
   protected String uid;
   @XmlElement(
      required = true
   )
   protected String url;
   protected String name;
   protected String selfSignedCertificate;

   public String getUid() {
      return this.uid;
   }

   public void setUid(String var1) {
      this.uid = var1;
   }

   public String getUrl() {
      return this.url;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getSelfSignedCertificate() {
      return this.selfSignedCertificate;
   }

   public void setSelfSignedCertificate(String var1) {
      this.selfSignedCertificate = var1;
   }
}
