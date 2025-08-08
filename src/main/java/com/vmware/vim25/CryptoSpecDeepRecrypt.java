package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CryptoSpecDeepRecrypt",
   propOrder = {"newKeyId"}
)
public class CryptoSpecDeepRecrypt extends CryptoSpec {
   @XmlElement(
      required = true
   )
   protected CryptoKeyId newKeyId;

   public CryptoKeyId getNewKeyId() {
      return this.newKeyId;
   }

   public void setNewKeyId(CryptoKeyId var1) {
      this.newKeyId = var1;
   }
}
