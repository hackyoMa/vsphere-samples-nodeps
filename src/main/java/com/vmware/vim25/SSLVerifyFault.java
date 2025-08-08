package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "SSLVerifyFault",
   propOrder = {"selfSigned", "thumbprint"}
)
public class SSLVerifyFault extends HostConnectFault {
   protected boolean selfSigned;
   @XmlElement(
      required = true
   )
   protected String thumbprint;

   public boolean isSelfSigned() {
      return this.selfSigned;
   }

   public void setSelfSigned(boolean var1) {
      this.selfSigned = var1;
   }

   public String getThumbprint() {
      return this.thumbprint;
   }

   public void setThumbprint(String var1) {
      this.thumbprint = var1;
   }
}
