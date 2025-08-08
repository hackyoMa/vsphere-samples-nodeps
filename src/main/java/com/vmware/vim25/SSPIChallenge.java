package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SSPIChallenge",
   propOrder = {"base64Token"}
)
public class SSPIChallenge extends VimFault {
   @XmlElement(
      required = true
   )
   protected String base64Token;

   public String getBase64Token() {
      return this.base64Token;
   }

   public void setBase64Token(String var1) {
      this.base64Token = var1;
   }
}
