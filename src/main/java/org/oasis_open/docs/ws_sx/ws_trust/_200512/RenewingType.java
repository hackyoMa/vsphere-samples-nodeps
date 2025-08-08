package org.oasis_open.docs.ws_sx.ws_trust._200512;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RenewingType"
)
public class RenewingType {
   @XmlAttribute(
      name = "Allow"
   )
   protected Boolean allow;
   @XmlAttribute(
      name = "OK"
   )
   protected Boolean ok;

   public Boolean isAllow() {
      return this.allow;
   }

   public void setAllow(Boolean var1) {
      this.allow = var1;
   }

   public boolean isOK() {
      return this.ok == null ? false : this.ok;
   }

   public void setOK(Boolean var1) {
      this.ok = var1;
   }
}
