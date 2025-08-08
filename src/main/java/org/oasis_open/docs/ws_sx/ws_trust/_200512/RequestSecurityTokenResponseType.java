package org.oasis_open.docs.ws_sx.ws_trust._200512;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RequestSecurityTokenResponseType",
   propOrder = {}
)
public class RequestSecurityTokenResponseType {
   @XmlElement(
      name = "TokenType",
      required = true
   )
   protected String tokenType;
   @XmlElement(
      name = "Lifetime"
   )
   protected LifetimeType lifetime;
   @XmlElement(
      name = "RequestedSecurityToken"
   )
   protected RequestedSecurityTokenType requestedSecurityToken;
   @XmlElement(
      name = "Renewing"
   )
   protected RenewingType renewing;
   @XmlElement(
      name = "BinaryExchange"
   )
   protected BinaryExchangeType binaryExchange;
   @XmlElement(
      name = "KeyType"
   )
   protected String keyType;
   @XmlElement(
      name = "SignatureAlgorithm"
   )
   protected String signatureAlgorithm;
   @XmlElement(
      name = "Delegatable"
   )
   protected Boolean delegatable;
   @XmlElement(
      name = "Status"
   )
   protected StatusType status;
   @XmlAttribute(
      name = "Context"
   )
   @XmlSchemaType(
      name = "anyURI"
   )
   protected String context;

   public String getTokenType() {
      return this.tokenType;
   }

   public void setTokenType(String var1) {
      this.tokenType = var1;
   }

   public LifetimeType getLifetime() {
      return this.lifetime;
   }

   public void setLifetime(LifetimeType var1) {
      this.lifetime = var1;
   }

   public RequestedSecurityTokenType getRequestedSecurityToken() {
      return this.requestedSecurityToken;
   }

   public void setRequestedSecurityToken(RequestedSecurityTokenType var1) {
      this.requestedSecurityToken = var1;
   }

   public RenewingType getRenewing() {
      return this.renewing;
   }

   public void setRenewing(RenewingType var1) {
      this.renewing = var1;
   }

   public BinaryExchangeType getBinaryExchange() {
      return this.binaryExchange;
   }

   public void setBinaryExchange(BinaryExchangeType var1) {
      this.binaryExchange = var1;
   }

   public String getKeyType() {
      return this.keyType;
   }

   public void setKeyType(String var1) {
      this.keyType = var1;
   }

   public String getSignatureAlgorithm() {
      return this.signatureAlgorithm;
   }

   public void setSignatureAlgorithm(String var1) {
      this.signatureAlgorithm = var1;
   }

   public Boolean isDelegatable() {
      return this.delegatable;
   }

   public void setDelegatable(Boolean var1) {
      this.delegatable = var1;
   }

   public StatusType getStatus() {
      return this.status;
   }

   public void setStatus(StatusType var1) {
      this.status = var1;
   }

   public String getContext() {
      return this.context;
   }

   public void setContext(String var1) {
      this.context = var1;
   }
}
