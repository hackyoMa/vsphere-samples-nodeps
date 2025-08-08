package com.rsa.names._2009._12.std_ext.ws_trust1_4.advice;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AdviceType",
   propOrder = {"attribute"}
)
public class AdviceType {
   @XmlElement(
      name = "Attribute",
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

   public void setAdviceSource(String var1) {
      this.adviceSource = var1;
   }
}
