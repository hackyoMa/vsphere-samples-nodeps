package org.oasis_open.docs.ws_sx.ws_trust._200512;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlValue;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "BinaryExchangeType",
   propOrder = {"value"}
)
public class BinaryExchangeType {
   @XmlValue
   protected String value;
   @XmlAttribute(
      name = "ValueType",
      required = true
   )
   @XmlSchemaType(
      name = "anyURI"
   )
   protected String valueType;
   @XmlAttribute(
      name = "EncodingType",
      required = true
   )
   @XmlSchemaType(
      name = "anyURI"
   )
   protected String encodingType;

   public String getValue() {
      return this.value;
   }

   public void setValue(String var1) {
      this.value = var1;
   }

   public String getValueType() {
      return this.valueType == null ? "http://schemas.xmlsoap.org/ws/2005/02/trust/spnego" : this.valueType;
   }

   public void setValueType(String var1) {
      this.valueType = var1;
   }

   public String getEncodingType() {
      return this.encodingType == null ? "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-soap-message-security-1.0#Base64Binary" : this.encodingType;
   }

   public void setEncodingType(String var1) {
      this.encodingType = var1;
   }
}
