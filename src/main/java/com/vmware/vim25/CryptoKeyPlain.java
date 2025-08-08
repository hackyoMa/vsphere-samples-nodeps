package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CryptoKeyPlain",
   propOrder = {"keyId", "algorithm", "keyData"}
)
public class CryptoKeyPlain extends DynamicData {
   @XmlElement(
      required = true
   )
   protected CryptoKeyId keyId;
   @XmlElement(
      required = true
   )
   protected String algorithm;
   @XmlElement(
      required = true
   )
   protected String keyData;

   public CryptoKeyId getKeyId() {
      return this.keyId;
   }

   public void setKeyId(CryptoKeyId var1) {
      this.keyId = var1;
   }

   public String getAlgorithm() {
      return this.algorithm;
   }

   public void setAlgorithm(String var1) {
      this.algorithm = var1;
   }

   public String getKeyData() {
      return this.keyData;
   }

   public void setKeyData(String var1) {
      this.keyData = var1;
   }
}
