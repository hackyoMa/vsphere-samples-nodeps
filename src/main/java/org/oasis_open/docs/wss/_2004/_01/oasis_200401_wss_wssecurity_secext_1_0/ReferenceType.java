package org.oasis_open.docs.wss._2004._01.oasis_200401_wss_wssecurity_secext_1_0;

import java.util.HashMap;
import java.util.Map;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAnyAttribute;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.namespace.QName;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ReferenceType"
)
public class ReferenceType {
   @XmlAttribute(
      name = "URI"
   )
   @XmlSchemaType(
      name = "anyURI"
   )
   protected String uri;
   @XmlAttribute(
      name = "ValueType"
   )
   @XmlSchemaType(
      name = "anyURI"
   )
   protected String valueType;
   @XmlAnyAttribute
   private Map<QName, String> otherAttributes = new HashMap();

   public String getURI() {
      return this.uri;
   }

   public void setURI(String var1) {
      this.uri = var1;
   }

   public String getValueType() {
      return this.valueType;
   }

   public void setValueType(String var1) {
      this.valueType = var1;
   }

   public Map<QName, String> getOtherAttributes() {
      return this.otherAttributes;
   }
}
