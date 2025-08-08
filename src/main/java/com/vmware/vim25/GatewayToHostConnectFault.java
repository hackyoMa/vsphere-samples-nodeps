package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GatewayToHostConnectFault",
   propOrder = {"hostname", "port"}
)
@XmlSeeAlso({GatewayToHostAuthFault.class, GatewayToHostTrustVerifyFault.class, GatewayHostNotReachable.class})
public class GatewayToHostConnectFault extends GatewayConnectFault {
   @XmlElement(
      required = true
   )
   protected String hostname;
   protected Integer port;

   public String getHostname() {
      return this.hostname;
   }

   public void setHostname(String var1) {
      this.hostname = var1;
   }

   public Integer getPort() {
      return this.port;
   }

   public void setPort(Integer var1) {
      this.port = var1;
   }
}
