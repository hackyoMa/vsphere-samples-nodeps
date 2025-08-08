package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "VspanPromiscuousPortNotSupported",
   propOrder = {"vspanSessionKey", "portKey"}
)
public class VspanPromiscuousPortNotSupported extends DvsFault {
   @XmlElement(
      required = true
   )
   protected String vspanSessionKey;
   @XmlElement(
      required = true
   )
   protected String portKey;

   public String getVspanSessionKey() {
      return this.vspanSessionKey;
   }

   public void setVspanSessionKey(String var1) {
      this.vspanSessionKey = var1;
   }

   public String getPortKey() {
      return this.portKey;
   }

   public void setPortKey(String var1) {
      this.portKey = var1;
   }
}
