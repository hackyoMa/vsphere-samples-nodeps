package oasis.names.tc.saml._2_0.assertion;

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
   protected String name;
   @XmlAttribute(
      name = "NameFormat"
   )
   @XmlSchemaType(
      name = "anyURI"
   )
   protected String nameFormat;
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

   public String getNameFormat() {
      return this.nameFormat;
   }

   public void setNameFormat(String var1) {
      this.nameFormat = var1;
   }

   public String getFriendlyName() {
      return this.friendlyName;
   }

   public void setFriendlyName(String var1) {
      this.friendlyName = var1;
   }
}
