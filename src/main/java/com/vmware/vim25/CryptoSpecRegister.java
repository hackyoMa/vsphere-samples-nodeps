package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CryptoSpecRegister",
   propOrder = {"cryptoKeyId"}
)
public class CryptoSpecRegister extends CryptoSpecNoOp {
   @XmlElement(
      required = true
   )
   protected CryptoKeyId cryptoKeyId;

   public CryptoKeyId getCryptoKeyId() {
      return this.cryptoKeyId;
   }

   public void setCryptoKeyId(CryptoKeyId var1) {
      this.cryptoKeyId = var1;
   }
}
