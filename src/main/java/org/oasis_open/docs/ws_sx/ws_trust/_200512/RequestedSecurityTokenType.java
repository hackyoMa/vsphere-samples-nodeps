package org.oasis_open.docs.ws_sx.ws_trust._200512;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAnyElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RequestedSecurityTokenType",
   propOrder = {"any"}
)
public class RequestedSecurityTokenType {
   @XmlAnyElement(
      lax = true
   )
   protected Object any;

   public Object getAny() {
      return this.any;
   }

   public void setAny(Object var1) {
      this.any = var1;
   }
}
