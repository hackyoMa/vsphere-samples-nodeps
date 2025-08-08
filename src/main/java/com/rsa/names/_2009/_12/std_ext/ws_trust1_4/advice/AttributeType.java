package com.rsa.names._2009._12.std_ext.ws_trust1_4.advice;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.adapters.NormalizedStringAdapter;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AttributeType",
   propOrder = {"attributeValue"}
)
public class AttributeType {
   @XmlElement(
      name = "AttributeValue"
   )
   protected List<Object> attributeValue;
   @XmlAttribute(
      name = "Name",
      required = true
   )
   @XmlJavaTypeAdapter(NormalizedStringAdapter.class)
   @XmlSchemaType(
      name = "normalizedString"
   )
   protected String name;
   @XmlAttribute(
      name = "FriendlyName"
   )
   protected String friendlyName;

   public List<Object> getAttributeValue() {
      if (this.attributeValue == null) {
         this.attributeValue = new ArrayList();
      }

      return this.attributeValue;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String getFriendlyName() {
      return this.friendlyName;
   }

   public void setFriendlyName(String var1) {
      this.friendlyName = var1;
   }
}
