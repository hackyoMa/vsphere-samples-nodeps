package org.oasis_open.docs.ws_sx.ws_trust._200512;

import com.rsa.names._2009._12.std_ext.ws_trust1_4.advice.AdviceSetType;
import java.util.HashMap;
import java.util.Map;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAnyAttribute;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.namespace.QName;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
   name = "RequestSecurityTokenType",
   propOrder = {}
)
public class RequestSecurityTokenType {
   @XmlElement(
      name = "TokenType"
   )
   protected String tokenType;
   @XmlElement(
      name = "RequestType",
      required = true
   )
   protected String requestType;
   @XmlElement(
      name = "Lifetime"
   )
   protected LifetimeType lifetime;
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
      name = "UseKey"
   )
   protected UseKeyType useKey;
   @XmlElement(
      name = "DelegateTo"
   )
   protected DelegateToType delegateTo;
   @XmlElement(
      name = "Delegatable"
   )
   protected Boolean delegatable;
   @XmlElement(
      name = "Participants"
   )
   protected ParticipantsType participants;
   @XmlElement(
      name = "AdviceSet",
      namespace = "http://www.rsa.com/names/2009/12/std-ext/WS-Trust1.4/advice"
   )
   protected AdviceSetType adviceSet;
   @XmlElement(
      name = "ValidateTarget"
   )
   protected ValidateTargetType validateTarget;
   @XmlElement(
      name = "RenewTarget"
   )
   protected RenewTargetType renewTarget;
   @XmlAttribute(
      name = "Context"
   )
   @XmlSchemaType(
      name = "anyURI"
   )
   protected String context;
   @XmlAnyAttribute
   private Map<QName, String> otherAttributes = new HashMap();

   public String getTokenType() {
      return this.tokenType;
   }

   public void setTokenType(String var1) {
      this.tokenType = var1;
   }

   public String getRequestType() {
      return this.requestType;
   }

   public void setRequestType(String var1) {
      this.requestType = var1;
   }

   public LifetimeType getLifetime() {
      return this.lifetime;
   }

   public void setLifetime(LifetimeType var1) {
      this.lifetime = var1;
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

   public UseKeyType getUseKey() {
      return this.useKey;
   }

   public void setUseKey(UseKeyType var1) {
      this.useKey = var1;
   }

   public DelegateToType getDelegateTo() {
      return this.delegateTo;
   }

   public void setDelegateTo(DelegateToType var1) {
      this.delegateTo = var1;
   }

   public Boolean isDelegatable() {
      return this.delegatable;
   }

   public void setDelegatable(Boolean var1) {
      this.delegatable = var1;
   }

   public ParticipantsType getParticipants() {
      return this.participants;
   }

   public void setParticipants(ParticipantsType var1) {
      this.participants = var1;
   }

   public AdviceSetType getAdviceSet() {
      return this.adviceSet;
   }

   public void setAdviceSet(AdviceSetType var1) {
      this.adviceSet = var1;
   }

   public ValidateTargetType getValidateTarget() {
      return this.validateTarget;
   }

   public void setValidateTarget(ValidateTargetType var1) {
      this.validateTarget = var1;
   }

   public RenewTargetType getRenewTarget() {
      return this.renewTarget;
   }

   public void setRenewTarget(RenewTargetType var1) {
      this.renewTarget = var1;
   }

   public String getContext() {
      return this.context;
   }

   public void setContext(String var1) {
      this.context = var1;
   }

   public Map<QName, String> getOtherAttributes() {
      return this.otherAttributes;
   }
}
