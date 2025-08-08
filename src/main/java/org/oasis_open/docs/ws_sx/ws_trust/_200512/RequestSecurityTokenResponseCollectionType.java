package org.oasis_open.docs.ws_sx.ws_trust._200512;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RequestSecurityTokenResponseCollectionType",
   propOrder = {"requestSecurityTokenResponse"}
)
public class RequestSecurityTokenResponseCollectionType {
   @XmlElement(
      name = "RequestSecurityTokenResponse",
      required = true
   )
   protected RequestSecurityTokenResponseType requestSecurityTokenResponse;

   public RequestSecurityTokenResponseType getRequestSecurityTokenResponse() {
      return this.requestSecurityTokenResponse;
   }

   public void setRequestSecurityTokenResponse(RequestSecurityTokenResponseType var1) {
      this.requestSecurityTokenResponse = var1;
   }
}
