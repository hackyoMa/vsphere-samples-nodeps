package oasis.names.tc.saml._2_0.assertion_;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "AttributeStatementType",
   propOrder = {"attribute"}
)
public class AttributeStatementType extends StatementAbstractType {
   @XmlElement(
      name = "Attribute"
   )
   protected List<AttributeType> attribute;

   public List<AttributeType> getAttribute() {
      if (this.attribute == null) {
         this.attribute = new ArrayList();
      }

      return this.attribute;
   }
}
