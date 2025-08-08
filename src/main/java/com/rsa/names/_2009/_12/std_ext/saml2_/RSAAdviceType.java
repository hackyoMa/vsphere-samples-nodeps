package com.rsa.names._2009._12.std_ext.saml2_;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import oasis.names.tc.saml._2_0.assertion_.AttributeType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RSAAdviceType",
   propOrder = {"attribute"}
)
public class RSAAdviceType {
   @XmlElement(
      name = "Attribute",
      namespace = "urn:oasis:names:tc:SAML:2.0:assertion",
      required = true
   )
   protected List<AttributeType> attribute;
   @XmlAttribute(
      name = "AdviceSource",
      required = true
   )
   @XmlSchemaType(
      name = "anyURI"
   )
   protected String adviceSource;

   public List<AttributeType> getAttribute() {
      if (this.attribute == null) {
         this.attribute = new ArrayList();
      }

      return this.attribute;
   }

   public String getAdviceSource() {
      return this.adviceSource;
   }

   public void setAdviceSource(String value) {
      this.adviceSource = value;
   }
}
