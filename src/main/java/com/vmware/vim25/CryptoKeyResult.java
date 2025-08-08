package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "CryptoKeyResult",
   propOrder = {"keyId", "success", "reason"}
)
public class CryptoKeyResult extends DynamicData {
   @XmlElement(
      required = true
   )
   protected CryptoKeyId keyId;
   protected boolean success;
   protected String reason;

   public CryptoKeyId getKeyId() {
      return this.keyId;
   }

   public void setKeyId(CryptoKeyId var1) {
      this.keyId = var1;
   }

   public boolean isSuccess() {
      return this.success;
   }

   public void setSuccess(boolean var1) {
      this.success = var1;
   }

   public String getReason() {
      return this.reason;
   }

   public void setReason(String var1) {
      this.reason = var1;
   }
}
