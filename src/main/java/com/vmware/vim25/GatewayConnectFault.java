package com.vmware.vim25;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "GatewayConnectFault",
   propOrder = {"gatewayType", "gatewayId", "gatewayInfo", "details"}
)
@XmlSeeAlso({GatewayNotFound.class, GatewayOperationRefused.class, GatewayNotReachable.class, GatewayToHostConnectFault.class})
public class GatewayConnectFault extends HostConnectFault {
   @XmlElement(
      required = true
   )
   protected String gatewayType;
   @XmlElement(
      required = true
   )
   protected String gatewayId;
   @XmlElement(
      required = true
   )
   protected String gatewayInfo;
   protected LocalizableMessage details;

   public String getGatewayType() {
      return this.gatewayType;
   }

   public void setGatewayType(String var1) {
      this.gatewayType = var1;
   }

   public String getGatewayId() {
      return this.gatewayId;
   }

   public void setGatewayId(String var1) {
      this.gatewayId = var1;
   }

   public String getGatewayInfo() {
      return this.gatewayInfo;
   }

   public void setGatewayInfo(String var1) {
      this.gatewayInfo = var1;
   }

   public LocalizableMessage getDetails() {
      return this.details;
   }

   public void setDetails(LocalizableMessage var1) {
      this.details = var1;
   }
}
