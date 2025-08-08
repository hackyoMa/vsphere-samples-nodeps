package org.w3._2000._09.xmldsig;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RetrievalMethodType",
   propOrder = {"transforms"}
)
public class RetrievalMethodType {
   @XmlElement(
      name = "Transforms"
   )
   protected TransformsType transforms;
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
