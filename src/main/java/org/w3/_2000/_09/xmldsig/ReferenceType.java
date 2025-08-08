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
   name = "ReferenceType",
   propOrder = {"transforms", "digestMethod", "digestValue"}
)
public class ReferenceType {
   @XmlElement(
      name = "Transforms"
   )
   protected TransformsType transforms;
   @XmlElement(
      name = "DigestMethod",
      required = true
   )
   protected DigestMethodType digestMethod;
   @XmlElement(
      name = "DigestValue",
      required = true
   )
   protected byte[] digestValue;
   @XmlAttribute(
      name = "Id"
   )
   @XmlJavaTypeAdapter(CollapsedStringAdapter.class)
   @XmlID
   @XmlSchemaType(
      name = "ID"
   )
   protected String id;
   @XmlAttribute(
      name = "URI"
   )
   @XmlSchemaType(
      name = "anyURI"
   )
   protected String uri;
   @XmlAttribute(
      name = "Type"
   )
   @XmlSchemaType(
      name = "anyURI"
   )
   protected String type;

   public TransformsType getTransforms() {
      return this.transforms;
   }

   public void setTransforms(TransformsType var1) {
      this.transforms = var1;
   }

   public DigestMethodType getDigestMethod() {
      return this.digestMethod;
   }

   public void setDigestMethod(DigestMethodType var1) {
      this.digestMethod = var1;
   }

   public byte[] getDigestValue() {
      return this.digestValue;
   }

   public void setDigestValue(byte[] var1) {
      this.digestValue = (byte[])var1;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public String getURI() {
      return this.uri;
   }

   public void setURI(String var1) {
      this.uri = var1;
   }

   public String getType() {
      return this.type;
   }

   public void setType(String var1) {
      this.type = var1;
   }
}
