package oasis.names.tc.saml._2_0.assertion_;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AttributeType",
   propOrder = {"attributeValue"}
)
public class AttributeType {
   @XmlElement(
      name = "AttributeValue",
      nillable = true
   )
   protected List<String> attributeValue;
   @XmlAttribute(
      name = "Name",
      required = true
   )
   protected String name;
   @XmlAttribute(
      name = "NameFormat"
   )
   protected String nameFormat;
   @XmlAttribute(
      name = "FriendlyName"
   )
   protected String friendlyName;

   public List<String> getAttributeValue() {
      if (this.attributeValue == null) {
         this.attributeValue = new ArrayList();
      }

      return this.attributeValue;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String value) {
      this.name = value;
   }

   public String getNameFormat() {
      return this.nameFormat == null ? "urn:oasis:names:tc:SAML:2.0:attrname-format:unspecified" : this.nameFormat;
   }

   public void setNameFormat(String value) {
      this.nameFormat = value;
   }

   public String getFriendlyName() {
      return this.friendlyName;
   }

   public void setFriendlyName(String value) {
      this.friendlyName = value;
   }
}
