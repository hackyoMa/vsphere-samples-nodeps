package org.w3._2000._09.xmldsig;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlID;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.adapters.CollapsedStringAdapter;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SignatureType",
   propOrder = {"signedInfo", "signatureValue", "keyInfo"}
)
public class SignatureType {
   @XmlElement(
      name = "SignedInfo",
      required = true
   )
   protected SignedInfoType signedInfo;
   @XmlElement(
      name = "SignatureValue",
      required = true
   )
   protected SignatureValueType signatureValue;
   @XmlElement(
      name = "KeyInfo"
   )
   protected KeyInfoType keyInfo;
   @XmlAttribute(
      name = "Id"
   )
   @XmlJavaTypeAdapter(CollapsedStringAdapter.class)
   @XmlID
   @XmlSchemaType(
      name = "ID"
   )
   protected String id;

   public SignedInfoType getSignedInfo() {
      return this.signedInfo;
   }

   public void setSignedInfo(SignedInfoType var1) {
      this.signedInfo = var1;
   }

   public SignatureValueType getSignatureValue() {
      return this.signatureValue;
   }

   public void setSignatureValue(SignatureValueType var1) {
      this.signatureValue = var1;
   }

   public KeyInfoType getKeyInfo() {
      return this.keyInfo;
   }

   public void setKeyInfo(KeyInfoType var1) {
      this.keyInfo = var1;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }
}
