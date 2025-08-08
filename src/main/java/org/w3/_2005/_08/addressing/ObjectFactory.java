package org.w3._2005._08.addressing;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;
import javax.xml.ws.wsaddressing.W3CEndpointReference;

@XmlRegistry
public class ObjectFactory {
   private static final QName _ProblemHeaderQName_QNAME = new QName("http://www.w3.org/2005/08/addressing", "ProblemHeaderQName");
   private static final QName _ReferenceParameters_QNAME = new QName("http://www.w3.org/2005/08/addressing", "ReferenceParameters");
   private static final QName _RetryAfter_QNAME = new QName("http://www.w3.org/2005/08/addressing", "RetryAfter");
   private static final QName _To_QNAME = new QName("http://www.w3.org/2005/08/addressing", "To");
   private static final QName _Metadata_QNAME = new QName("http://www.w3.org/2005/08/addressing", "Metadata");
   private static final QName _MessageID_QNAME = new QName("http://www.w3.org/2005/08/addressing", "MessageID");
   private static final QName _ProblemIRI_QNAME = new QName("http://www.w3.org/2005/08/addressing", "ProblemIRI");
   private static final QName _From_QNAME = new QName("http://www.w3.org/2005/08/addressing", "From");
   private static final QName _ReplyTo_QNAME = new QName("http://www.w3.org/2005/08/addressing", "ReplyTo");
   private static final QName _Action_QNAME = new QName("http://www.w3.org/2005/08/addressing", "Action");
   private static final QName _FaultTo_QNAME = new QName("http://www.w3.org/2005/08/addressing", "FaultTo");
   private static final QName _ProblemAction_QNAME = new QName("http://www.w3.org/2005/08/addressing", "ProblemAction");
   private static final QName _RelatesTo_QNAME = new QName("http://www.w3.org/2005/08/addressing", "RelatesTo");

   public ProblemActionType createProblemActionType() {
      return new ProblemActionType();
   }

   public AttributedURIType createAttributedURIType() {
      return new AttributedURIType();
   }

   public AttributedQNameType createAttributedQNameType() {
      return new AttributedQNameType();
   }

   public AttributedUnsignedLongType createAttributedUnsignedLongType() {
      return new AttributedUnsignedLongType();
   }

   public MetadataType createMetadataType() {
      return new MetadataType();
   }

   public ReferenceParametersType createReferenceParametersType() {
      return new ReferenceParametersType();
   }

   public RelatesToType createRelatesToType() {
      return new RelatesToType();
   }

   @XmlElementDecl(
      namespace = "http://www.w3.org/2005/08/addressing",
      name = "ProblemHeaderQName"
   )
   public JAXBElement<AttributedQNameType> createProblemHeaderQName(AttributedQNameType var1) {
      return new JAXBElement(_ProblemHeaderQName_QNAME, AttributedQNameType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://www.w3.org/2005/08/addressing",
      name = "ReferenceParameters"
   )
   public JAXBElement<ReferenceParametersType> createReferenceParameters(ReferenceParametersType var1) {
      return new JAXBElement(_ReferenceParameters_QNAME, ReferenceParametersType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://www.w3.org/2005/08/addressing",
      name = "RetryAfter"
   )
   public JAXBElement<AttributedUnsignedLongType> createRetryAfter(AttributedUnsignedLongType var1) {
      return new JAXBElement(_RetryAfter_QNAME, AttributedUnsignedLongType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://www.w3.org/2005/08/addressing",
      name = "To"
   )
   public JAXBElement<AttributedURIType> createTo(AttributedURIType var1) {
      return new JAXBElement(_To_QNAME, AttributedURIType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://www.w3.org/2005/08/addressing",
      name = "Metadata"
   )
   public JAXBElement<MetadataType> createMetadata(MetadataType var1) {
      return new JAXBElement(_Metadata_QNAME, MetadataType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://www.w3.org/2005/08/addressing",
      name = "MessageID"
   )
   public JAXBElement<AttributedURIType> createMessageID(AttributedURIType var1) {
      return new JAXBElement(_MessageID_QNAME, AttributedURIType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://www.w3.org/2005/08/addressing",
      name = "ProblemIRI"
   )
   public JAXBElement<AttributedURIType> createProblemIRI(AttributedURIType var1) {
      return new JAXBElement(_ProblemIRI_QNAME, AttributedURIType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://www.w3.org/2005/08/addressing",
      name = "From"
   )
   public JAXBElement<W3CEndpointReference> createFrom(W3CEndpointReference var1) {
      return new JAXBElement(_From_QNAME, W3CEndpointReference.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://www.w3.org/2005/08/addressing",
      name = "ReplyTo"
   )
   public JAXBElement<W3CEndpointReference> createReplyTo(W3CEndpointReference var1) {
      return new JAXBElement(_ReplyTo_QNAME, W3CEndpointReference.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://www.w3.org/2005/08/addressing",
      name = "Action"
   )
   public JAXBElement<AttributedURIType> createAction(AttributedURIType var1) {
      return new JAXBElement(_Action_QNAME, AttributedURIType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://www.w3.org/2005/08/addressing",
      name = "FaultTo"
   )
   public JAXBElement<W3CEndpointReference> createFaultTo(W3CEndpointReference var1) {
      return new JAXBElement(_FaultTo_QNAME, W3CEndpointReference.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://www.w3.org/2005/08/addressing",
      name = "ProblemAction"
   )
   public JAXBElement<ProblemActionType> createProblemAction(ProblemActionType var1) {
      return new JAXBElement(_ProblemAction_QNAME, ProblemActionType.class, (Class)null, var1);
   }

   @XmlElementDecl(
      namespace = "http://www.w3.org/2005/08/addressing",
      name = "RelatesTo"
   )
   public JAXBElement<RelatesToType> createRelatesTo(RelatesToType var1) {
      return new JAXBElement(_RelatesTo_QNAME, RelatesToType.class, (Class)null, var1);
   }
}
