package org.oasis_open.docs.ws_sx.ws_trust._200512;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAnyElement;
import javax.xml.bind.annotation.XmlType;
import org.w3c.dom.Element;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "ValidateTargetType",
   propOrder = {"any"}
)
public class ValidateTargetType {
   @XmlAnyElement
   protected Element any;

   public Element getAny() {
      return this.any;
   }

   public void setAny(Element var1) {
      this.any = var1;
   }
}
