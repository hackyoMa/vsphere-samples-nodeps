package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "MultipleCertificatesVerifyFaultThumbprintData",
   propOrder = {"port", "thumbprint"}
)
public class MultipleCertificatesVerifyFaultThumbprintData extends DynamicData {
   protected int port;
   @XmlElement(
      required = true
   )
   protected String thumbprint;

   public int getPort() {
      return this.port;
   }

   public void setPort(int var1) {
      this.port = var1;
   }

   public String getThumbprint() {
      return this.thumbprint;
   }

   public void setThumbprint(String var1) {
      this.thumbprint = var1;
   }
}
