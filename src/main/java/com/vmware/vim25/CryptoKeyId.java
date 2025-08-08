package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CryptoKeyId",
   propOrder = {"keyId", "providerId"}
)
public class CryptoKeyId extends DynamicData {
   @XmlElement(
      required = true
   )
   protected String keyId;
   protected KeyProviderId providerId;

   public String getKeyId() {
      return this.keyId;
   }

   public void setKeyId(String var1) {
      this.keyId = var1;
   }

   public KeyProviderId getProviderId() {
      return this.providerId;
   }

   public void setProviderId(KeyProviderId var1) {
      this.providerId = var1;
   }
}
