package com.vmware.vapi.internal.saml;

import com.rsa.names._2009._12.std_ext.saml2_.RSAAdviceType;
import com.rsa.names._2009._12.std_ext.saml2_.RenewRestrictionType;
import com.rsa.names._2010._04.std_prof.saml2_.AttributeNames;
import com.vmware.vapi.internal.saml.exception.ParserException;
import com.vmware.vapi.saml.Advice;
import com.vmware.vapi.saml.ConfirmationType;
import com.vmware.vapi.saml.IssuerNameId;
import com.vmware.vapi.saml.PrincipalId;
import com.vmware.vapi.saml.SamlToken;
import com.vmware.vapi.saml.SubjectNameId;
import com.vmware.vapi.saml.ValidatableSamlTokenEx;
import com.vmware.vapi.saml.XmlParserFactory;
import com.vmware.vapi.saml.exception.InvalidSignatureException;
import com.vmware.vapi.saml.exception.InvalidTimingException;
import com.vmware.vapi.saml.exception.InvalidTokenException;
import com.vmware.vapi.saml.exception.MalformedTokenException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.StringReader;
import java.math.BigInteger;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.crypto.KeySelector;
import javax.xml.crypto.MarshalException;
import javax.xml.crypto.dsig.XMLSignature;
import javax.xml.crypto.dsig.XMLSignatureException;
import javax.xml.crypto.dsig.XMLSignatureFactory;
import javax.xml.crypto.dsig.dom.DOMValidateContext;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.dom.DOMSource;
import javax.xml.validation.Schema;
import oasis.names.tc.saml._2_0.assertion_.AdviceType;
import oasis.names.tc.saml._2_0.assertion_.AssertionType;
import oasis.names.tc.saml._2_0.assertion_.AttributeStatementType;
import oasis.names.tc.saml._2_0.assertion_.AttributeType;
import oasis.names.tc.saml._2_0.assertion_.AudienceRestrictionType;
import oasis.names.tc.saml._2_0.assertion_.ConditionAbstractType;
import oasis.names.tc.saml._2_0.assertion_.ConditionsType;
import oasis.names.tc.saml._2_0.assertion_.KeyInfoConfirmationDataType;
import oasis.names.tc.saml._2_0.assertion_.NameIDType;
import oasis.names.tc.saml._2_0.assertion_.ProxyRestrictionType;
import oasis.names.tc.saml._2_0.assertion_.StatementAbstractType;
import oasis.names.tc.saml._2_0.assertion_.SubjectConfirmationDataType;
import oasis.names.tc.saml._2_0.assertion_.SubjectConfirmationType;
import oasis.names.tc.saml._2_0.assertion_.SubjectType;
import oasis.names.tc.saml._2_0.conditions.delegation_.DelegateType;
import oasis.names.tc.saml._2_0.conditions.delegation_.DelegationRestrictionType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3._2000._09.xmldsig_.KeyInfoType;
import org.w3._2000._09.xmldsig_.X509DataType;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

public class SamlTokenImpl implements ValidatableSamlTokenEx {
   private long _startTime;
   private long _expirationTime;
   private boolean _isRenewable;
   private boolean _isDelegable;
   private ConfirmationType _confirmationType;
   private PrincipalId _subjectUPN;
   private SubjectNameId _subjectId;
   private IssuerNameId _issuerId;
   private final Document _parsedToken;
   private long _issueInstant;
   private String _id;
   private List<SamlToken.TokenDelegate> _delegationChain;
   private List<ValidatableSamlTokenEx.TokenDelegateEx> _delegationChainEx;
   private Set<String> _audienceRestrictionList;
   private X509Certificate _confirmationCertificate;
   private List<Advice> _advice;
   private List<PrincipalId> _groups;
   private boolean _isSolution;
   private final AtomicBoolean _tokenValidated;
   private final AtomicBoolean _allowTokenAccess;
   private static final Schema SAML_SCHEMA = loadSamlSchema();
   private XMLGregorianCalendar _subjConfExp;
   private static final String SAML_SCHEMA_FILENAME = "profiled-saml-schema-assertion-2.0.xsd";
   private static final String DEFAULT_TIME_ZONE = "GMT";
   private static final String BEARER_CONFIRMATION = "urn:oasis:names:tc:SAML:2.0:cm:bearer";
   private static final String HOLDER_OF_KEY_CONFIRMATION = "urn:oasis:names:tc:SAML:2.0:cm:holder-of-key";
   private static final String XMLNS_NS_URI = "http://www.w3.org/2000/xmlns/";
   private static final String SIGNATURE_ELEMENT_NAME = "Signature";
   private static final String ASSERTION_ID_ATTR_NAME = "ID";
   private static final String SIGNATURE_VALIDATION_ERROR_MSG = "Signature validation failed";
   private static final String PARSING_TOKEN_ERROR_MSG = "Error parsing SAML token.";
   private static final String PARSE_DELEGATION_ERR_MSG = "Cannot parse delegation restrictions.";
   private static final String X509_CERT_FACTORY_TYPE = "X.509";
   private static final String CERTIFICATE_PARSE_ERR_MSG = "Cannot parse user's confirmation certificate";
   private static final String SUBJ_CONF_DATA_NOT_FOUNT_MSG = "Cannot find subject confirmation data";
   private static final String SUBJ_CONF_DATA_WRONG_TYPE_MSG = "SubjectConfirmationData is not instance of KeyInfoConfirmationData type which is necessary for this kind of tokens (HOK).";
   private static final String ERR_LOADNIG_SAML_SCHEMA = "An error occured while loading SAML schema.";
   private static final String PARSE_GROUPS_ERR_MSG = "Cannot parse group information";
   private static final String PARSE_ISSOLUTION_ERR_MSG = "Value for attribute isSolution is not valid.";
   private static final String UPN_FORMAT_URI = "http://schemas.xmlsoap.org/claims/UPN";
   private static final long MILLISECONDS_PER_SECOND = 1000L;
   private static final XmlParserFactory xmlParserFactory = XmlParserFactory.Factory.createSecureXmlParserFactory();
   private final Logger _log;
   private final JAXBContext _jaxbContext;

   private SamlTokenImpl(String sourceType, Document tokenDoc, JAXBContext jaxbContext, Boolean allowNonUpnFormat) throws InvalidTokenException {
      this._delegationChain = Collections.emptyList();
      this._delegationChainEx = Collections.emptyList();
      this._audienceRestrictionList = Collections.emptySet();
      this._advice = Collections.emptyList();
      this._groups = Collections.emptyList();
      this._tokenValidated = new AtomicBoolean(false);
      this._allowTokenAccess = new AtomicBoolean(false);
      this._log = LoggerFactory.getLogger(SamlTokenImpl.class);
      ValidateUtil.validateNotNull(tokenDoc, "token " + sourceType);
      ValidateUtil.validateNotNull(jaxbContext, "JAXBContext");
      this._jaxbContext = jaxbContext;
      this._parsedToken = tokenDoc;
      this.validateAndPopulate(allowNonUpnFormat);
      markAssertionIdAttribute(this._parsedToken.getDocumentElement());
      this._log.info("SAML token for " + this._subjectId + " successfully parsed from " + sourceType);
   }

   public SamlTokenImpl(String xml, JAXBContext jaxbContext) throws InvalidTokenException {
      this("XML", parseTokenXmlToDom(xml), jaxbContext, false);
   }

   public SamlTokenImpl(Element tokenRoot, JAXBContext jaxbContext) throws InvalidTokenException {
      this("Element", createStandaloneCopy(tokenRoot), jaxbContext, false);
   }

   public SamlTokenImpl(String xml, JAXBContext jaxbContext, Boolean allowDelegateInNonUpnFormat) throws InvalidTokenException {
      this("XML", parseTokenXmlToDom(xml), jaxbContext, allowDelegateInNonUpnFormat);
   }

   public SamlTokenImpl(Element tokenRoot, JAXBContext jaxbContext, Boolean allowDelegateInNonUpnFormat) throws InvalidTokenException {
      this("Element", createStandaloneCopy(tokenRoot), jaxbContext, allowDelegateInNonUpnFormat);
   }

   public Date getStartTime() {
      this.checkAccessAllowed();
      return new Date(this._startTime);
   }

   public Date getExpirationTime() {
      this.checkAccessAllowed();
      return new Date(this._expirationTime);
   }

   public boolean isRenewable() {
      this.checkAccessAllowed();
      return this._isRenewable;
   }

   public boolean isDelegable() {
      this.checkAccessAllowed();
      return this._isDelegable;
   }

   public ConfirmationType getConfirmationType() {
      this.checkAccessAllowed();
      return this._confirmationType;
   }

   public String toXml() {
      this.checkAccessAllowed();

      try {
         return Util.serializeToString(this._parsedToken.getDocumentElement());
      } catch (ParserException var2) {
         throw new IllegalStateException(var2);
      }
   }

   public Node importTo(Document hostDocument) {
      ValidateUtil.validateNotNull(hostDocument, "Host document");
      Element clonedTokenElement = (Element)hostDocument.importNode(this._parsedToken.getDocumentElement(), true);
      markAssertionIdAttribute(clonedTokenElement);
      return clonedTokenElement;
   }

   public void export(Result destination) {
      this.checkAccessAllowed();
      TransformerFactory xfrmFactory = TransformerFactory.newInstance();

      Transformer xfrm;
      try {
         xfrm = xfrmFactory.newTransformer();
      } catch (TransformerConfigurationException var6) {
         throw new IllegalStateException("Failed to create XML identity transformer (incompliant Java implementation?)", var6);
      }

      try {
         xfrm.transform(new DOMSource(this._parsedToken), destination);
      } catch (TransformerException var5) {
         throw new IllegalArgumentException("Exporting SAML XML failed with the supplied destination", var5);
      }
   }

   public PrincipalId getSubject() {
      this.checkAccessAllowed();
      return this._subjectUPN;
   }

   public SubjectNameId getSubjectNameId() {
      this.checkAccessAllowed();
      return this._subjectId;
   }

   public IssuerNameId getIssuerNameId() {
      this.checkAccessAllowed();
      return this._issuerId;
   }

   public String getId() {
      this.checkAccessAllowed();
      return this._id;
   }

   public List<SamlToken.TokenDelegate> getDelegationChain() {
      this.checkAccessAllowed();
      return this._delegationChain;
   }

   public List<ValidatableSamlTokenEx.TokenDelegateEx> getDelegationChainEx() {
      this.checkAccessAllowed();
      return this._delegationChainEx;
   }

   public Set<String> getAudience() {
      this.checkAccessAllowed();
      return this._audienceRestrictionList;
   }

   public X509Certificate getConfirmationCertificate() {
      this.checkAccessAllowed();
      return this._confirmationCertificate;
   }

   public List<Advice> getAdvice() {
      this.checkAccessAllowed();
      return this._advice;
   }

   public List<PrincipalId> getGroupList() {
      this.checkAccessAllowed();
      return this._groups;
   }

   public boolean isSolution() {
      this.checkAccessAllowed();
      return this._isSolution;
   }

   public void validate(X509Certificate[] trustedRootCertificates, long clockToleranceSec) throws InvalidTokenException {
      ValidateUtil.validateNotEmpty(trustedRootCertificates, "Trusted root certificates");
      KeySelector signKeySelector = new X509TrustChainKeySelector(trustedRootCertificates);
      if (this.validateSignature(signKeySelector)) {
         this.validateWithinTokenLifePeriod(clockToleranceSec);
         this.validateSubjectConfirmationExpDate();
         this._tokenValidated.set(true);
         this._log.debug("Token is successfully validated");
      } else {
         this._log.info("SAML token cannot be constructed: Signature validation failed");
         throw new InvalidSignatureException("Signature validation failed");
      }
   }

   public void allowTokenAccess() {
      this._allowTokenAccess.set(true);
   }

   private void validateAndPopulate(Boolean allowNonUpnFormat) throws InvalidTokenException {
      JAXBElement jaxbParserResult = null;

      try {
         Unmarshaller unmarshaller = this._jaxbContext.createUnmarshaller();
         unmarshaller.setSchema(SAML_SCHEMA);
         jaxbParserResult = (JAXBElement)unmarshaller.unmarshal(this._parsedToken);
      } catch (JAXBException var4) {
         this._log.info((String)"Error parsing SAML token.", (Throwable)var4);
         throw new MalformedTokenException("Error parsing SAML token.", var4);
      }

      AssertionType assertion = (AssertionType)jaxbParserResult.getValue();
      this.parseAssertionAttributes(assertion);
      this.parseConditions(assertion.getConditions(), allowNonUpnFormat);
      this.parseSubject(assertion.getSubject());
      this.parseIssuer(assertion.getIssuer());
      this.parseAuthnStatement(assertion.getAuthnStatementOrAttributeStatement());
      if (assertion.getAuthnStatementOrAttributeStatement() != null) {
         this.parseAttributeStatement(assertion.getAuthnStatementOrAttributeStatement());
      }

      if (assertion.getAdvice() != null) {
         this.parseAdvice(assertion.getAdvice());
      }

      this._log.debug("Token fields are successfully populated");
   }

   private void parseAssertionAttributes(AssertionType assertion) {
      this._issueInstant = assertion.getIssueInstant().toGregorianCalendar(TimeZone.getTimeZone("GMT"), (Locale)null, (XMLGregorianCalendar)null).getTimeInMillis();
      this._id = assertion.getID();

      assert this._id != null : "assertion ID is required attribute";

      if (this._log.isDebugEnabled()) {
         this._log.debug("SAML assertion attributes successfully parsed. Got issueInstant: " + new Date(this._issueInstant));
      }

   }

   private boolean validateSignature(KeySelector keySelector) throws MalformedTokenException {
      NodeList securityNodeList = this._parsedToken.getElementsByTagNameNS("http://www.w3.org/2000/09/xmldsig#", "Signature");
      XMLSignatureFactory fac = XMLSignatureFactory.getInstance();
      DOMValidateContext valContext = new DOMValidateContext(keySelector, securityNodeList.item(0));
      boolean isValid = false;

      try {
         XMLSignature signature = fac.unmarshalXMLSignature(valContext);
         isValid = signature.validate(valContext);
      } catch (MarshalException var7) {
         this._log.error((String)"Signature validation failed", (Throwable)var7);
         throw new MalformedTokenException("Signature validation failed", var7);
      } catch (XMLSignatureException var8) {
         this._log.error((String)"Signature validation failed", (Throwable)var8);
         throw new MalformedTokenException("Signature validation failed", var8);
      }

      this._log.debug("SAML token signature is valid status: " + isValid);
      return isValid;
   }

   private static Document parseTokenXmlToDom(String xmlToken) throws MalformedTokenException {
      if (xmlToken == null) {
         return null;
      } else {
         Logger log = LoggerFactory.getLogger(SamlTokenImpl.class);

         String message;
         try {
            Document parsedToken = xmlParserFactory.newDocumentBuilder().parse(new InputSource(new StringReader(xmlToken)));
            return parsedToken;
         } catch (SAXException var5) {
            log.info((String)"Error parsing SAML token.", (Throwable)var5);
            throw new MalformedTokenException("Error parsing SAML token.", var5);
         } catch (IOException var6) {
            message = "Error reading from in-memory stream (heap space exhausted?)";
            log.error((String)message, (Throwable)var6);
            throw new IllegalStateException(message, var6);
         } catch (ParserConfigurationException var7) {
            message = "DOM Document builder is not available (incompatible Java implementation?)";
            log.error((String)message, (Throwable)var7);
            throw new IllegalStateException(message, var7);
         }
      }
   }

   private static Document createStandaloneCopy(Element element) {
      Map<String, String> visibleNamespaces = new HashMap();

      for(Node walker = element.getParentNode(); walker != null && walker.getNodeType() == 1; walker = walker.getParentNode()) {
         NamedNodeMap attrs = walker.getAttributes();

         for(int i = 0; i < attrs.getLength(); ++i) {
            Attr attr = (Attr)attrs.item(i);
            if ("http://www.w3.org/2000/xmlns/".equals(attr.getNamespaceURI()) && !visibleNamespaces.containsKey(attr.getName())) {
               visibleNamespaces.put(attr.getName(), attr.getValue());
            }
         }
      }

      Transformer tx;
      try {
         tx = TransformerFactory.newInstance().newTransformer();
      } catch (TransformerException var10) {
         throw new IllegalStateException("Failed to create identity XML transformer. Incompatible Java platform?", var10);
      }

      DOMResult result = new DOMResult();

      try {
         tx.transform(new DOMSource(element), result);
      } catch (TransformerException var9) {
         throw new IllegalStateException("Unexpected failure in Identity DOM-to-DOM transformation", var9);
      }

      Document standaloneDoc = (Document)result.getNode();
      Element standaloneToken = standaloneDoc.getDocumentElement();
      Iterator i$ = visibleNamespaces.entrySet().iterator();

      while(i$.hasNext()) {
         Entry<String, String> nsAttr = (Entry)i$.next();
         standaloneToken.setAttributeNS("http://www.w3.org/2000/xmlns/", (String)nsAttr.getKey(), (String)nsAttr.getValue());
      }

      return standaloneDoc;
   }

   private void parseConditions(ConditionsType conditions, Boolean allowNonUpnFormat) throws MalformedTokenException {
      this._startTime = conditions.getNotBefore().toGregorianCalendar(TimeZone.getTimeZone("GMT"), (Locale)null, (XMLGregorianCalendar)null).getTimeInMillis();
      this._expirationTime = conditions.getNotOnOrAfter().toGregorianCalendar(TimeZone.getTimeZone("GMT"), (Locale)null, (XMLGregorianCalendar)null).getTimeInMillis();
      List<ConditionAbstractType> conditionList = conditions.getConditionOrAudienceRestrictionOrOneTimeUseOrProxyRestriction();
      Iterator i$ = conditionList.iterator();

      while(true) {
         while(i$.hasNext()) {
            ConditionAbstractType condition = (ConditionAbstractType)i$.next();
            BigInteger count;
            if (condition instanceof ProxyRestrictionType) {
               count = ((ProxyRestrictionType)condition).getCount();
               this._isDelegable = count != null && count.longValue() > 0L;
            } else if (condition instanceof AudienceRestrictionType) {
               HashSet<String> audienceSet = new HashSet();
               audienceSet.addAll(((AudienceRestrictionType)condition).getAudience());
               this._audienceRestrictionList = Collections.unmodifiableSet(audienceSet);
            } else if (!(condition instanceof RenewRestrictionType)) {
               if (condition instanceof DelegationRestrictionType) {
                  this.parseDelegationChain((DelegationRestrictionType)condition, allowNonUpnFormat);
               }
            } else {
               count = ((RenewRestrictionType)condition).getCount();
               this._isRenewable = count != null && count.longValue() > 0L;
            }
         }

         if (this._log.isDebugEnabled()) {
            this._log.debug("Conditions parsed successfully. Got startTime: " + new Date(this._startTime) + " expirationTime: " + new Date(this._expirationTime));
         }

         return;
      }
   }

   private void validateWithinTokenLifePeriod(long clockToleranceSec) throws InvalidTimingException {
      if (this._expirationTime < this._startTime) {
         String message = "Start time / Expiration time not valid: StartTime: " + new Date(this._startTime) + " ExpirationTime: " + new Date(this._expirationTime);
         this._log.error(message);
         throw new InvalidTimingException(message);
      } else {
         long currentTime = Calendar.getInstance(TimeZone.getTimeZone("GMT")).getTimeInMillis();
         long effectiveExpirationTime = this._expirationTime + clockToleranceSec * 1000L;
         if (effectiveExpirationTime < currentTime) {
            String message = "Token expiration date: " + new Date(this._expirationTime) + " is in the past.";
            this._log.info(message);
            throw new InvalidTimingException(message);
         }
      }
   }

   private void parseDelegationChain(DelegationRestrictionType delegation, Boolean allowNonUpnFormat) throws MalformedTokenException {
      List<ValidatableSamlTokenEx.TokenDelegateEx> delegationChain = new ArrayList();

      DelegateType delegate;
      PrincipalId subject;
      for(Iterator i$ = delegation.getDelegate().iterator(); i$.hasNext(); delegationChain.add(new SamlTokenImpl.TokenDelegateExImpl(new SubjectNameId(delegate.getNameID().getValue(), delegate.getNameID().getFormat()), subject, delegate.getDelegationInstant().toGregorianCalendar(TimeZone.getTimeZone("GMT"), (Locale)null, (XMLGregorianCalendar)null).getTimeInMillis()))) {
         delegate = (DelegateType)i$.next();

         try {
            subject = parseSubject(delegate.getNameID(), allowNonUpnFormat);
         } catch (ParserException var8) {
            this._log.error((String)"Cannot parse delegation restrictions.", (Throwable)var8);
            throw new MalformedTokenException("Cannot parse delegation restrictions.", var8);
         }
      }

      Collections.sort(delegationChain, new Comparator<SamlToken.TokenDelegate>() {
         public int compare(SamlToken.TokenDelegate o1, SamlToken.TokenDelegate o2) {
            long o1Date = o1.getDelegationDate().getTime();
            long o2Date = o2.getDelegationDate().getTime();
            return o1Date < o2Date ? -1 : (o1Date == o2Date ? 0 : 1);
         }
      });
      this._delegationChainEx = Collections.unmodifiableList(delegationChain);
      this._delegationChain = Collections.unmodifiableList(delegationChain);
   }

   private void parseSubject(SubjectType subject) throws MalformedTokenException {
      NameIDType subjectNameID = subject.getNameID();
      this._subjectId = getSubjectId(subjectNameID);

      try {
         if (this._subjectId.getFormat().equalsIgnoreCase("http://schemas.xmlsoap.org/claims/UPN")) {
            this._subjectUPN = PrincipalIdParser.parseUpn(subjectNameID.getValue());
         }
      } catch (ParserException var5) {
         String upnParsingErrMsg = "Cannot parse subject because its value is not in UPN format";
         this._log.debug((String)upnParsingErrMsg, (Throwable)var5);
         throw new MalformedTokenException(upnParsingErrMsg, var5);
      }

      SubjectConfirmationType subConf = subject.getSubjectConfirmation();
      if (subConf.getMethod().equalsIgnoreCase("urn:oasis:names:tc:SAML:2.0:cm:bearer")) {
         SubjectConfirmationDataType subConfData = subConf.getSubjectConfirmationData();
         this._subjConfExp = subConfData.getNotOnOrAfter();
         this._confirmationType = ConfirmationType.BEARER;
      } else if (subConf.getMethod().equalsIgnoreCase("urn:oasis:names:tc:SAML:2.0:cm:holder-of-key")) {
         this.parseHolderOfKeyConfirmation(subject);
         this._confirmationType = ConfirmationType.HOLDER_OF_KEY;
      }

      if (this._log.isDebugEnabled()) {
         this._log.debug(this._subjectId + " successfully extracted from the token");
         this._log.debug("Got confirmation type: " + this._confirmationType);
      }

   }

   private void parseIssuer(NameIDType issuer) throws MalformedTokenException {
      this._issuerId = null;
      if (issuer != null) {
         try {
            this._issuerId = new IssuerNameId(issuer.getValue(), issuer.getFormat());
            if (this._log.isDebugEnabled()) {
               this._log.debug(this._issuerId + " successfully extracted from the token");
            }
         } catch (Exception var3) {
            this._log.debug((String)"Cannot parse issuer.", (Throwable)var3);
            throw new MalformedTokenException("Invalid issuer.", var3);
         }
      }

   }

   private void validateSubjectConfirmationExpDate() throws InvalidTimingException {
      if (this._subjConfExp != null) {
         long subjConfExp = this._subjConfExp.toGregorianCalendar(TimeZone.getTimeZone("GMT"), (Locale)null, (XMLGregorianCalendar)null).getTimeInMillis();
         if (subjConfExp > this._expirationTime) {
            String message = "Subject confirmation expiration time is not valid: Subject time: " + new Date(subjConfExp) + " Token ExpirationTime: " + new Date(this._expirationTime);
            this._log.error(message);
            throw new InvalidTimingException(message);
         }
      }

   }

   private static PrincipalId parseSubject(NameIDType subject, Boolean allowNonUpnFormat) throws ParserException {
      String subjectFormat = subject.getFormat();
      String nameQualifier = subject.getNameQualifier();
      if (allowNonUpnFormat || subjectFormat.equalsIgnoreCase("http://schemas.xmlsoap.org/claims/UPN") && nameQualifier == null) {
         PrincipalId principal = null;
         if (subjectFormat.equalsIgnoreCase("http://schemas.xmlsoap.org/claims/UPN")) {
            principal = PrincipalIdParser.parseUpn(subject.getValue());
         }

         return principal;
      } else {
         throw new ParserException(String.format("Failed to parse subject: format = '%s', name qualifier = '%s'", subjectFormat, nameQualifier));
      }
   }

   private static SubjectNameId getSubjectId(NameIDType subject) {
      assert subject != null;

      return new SubjectNameId(subject.getValue(), subject.getFormat());
   }

   private void parseHolderOfKeyConfirmation(SubjectType subject) throws MalformedTokenException {
      SubjectConfirmationDataType subjectConfirmationData = subject.getSubjectConfirmation().getSubjectConfirmationData();
      if (!(subjectConfirmationData instanceof KeyInfoConfirmationDataType)) {
         this._log.error("SubjectConfirmationData is not instance of KeyInfoConfirmationData type which is necessary for this kind of tokens (HOK).");
         throw new MalformedTokenException("SubjectConfirmationData is not instance of KeyInfoConfirmationData type which is necessary for this kind of tokens (HOK).");
      } else {
         KeyInfoType keyInfo = (KeyInfoType)getTheValue(subjectConfirmationData.getContent(), KeyInfoType.class);
         X509DataType x509Data = keyInfo != null ? (X509DataType)getTheValue(keyInfo.getContent(), X509DataType.class) : null;
         byte[] cert = x509Data != null ? (byte[])getTheValue(x509Data.getX509IssuerSerialOrX509SKIOrX509SubjectName(), byte[].class) : null;
         if (cert != null) {
            try {
               CertificateFactory cf = CertificateFactory.getInstance("X.509");
               this._confirmationCertificate = (X509Certificate)cf.generateCertificate(new ByteArrayInputStream(cert));
            } catch (CertificateException var7) {
               this._log.error((String)"Cannot parse user's confirmation certificate", (Throwable)var7);
               throw new MalformedTokenException("Cannot parse user's confirmation certificate", var7);
            }
         }

         if (this._confirmationCertificate == null) {
            this._log.error("Cannot find subject confirmation data");
            throw new MalformedTokenException("Cannot find subject confirmation data");
         }
      }
   }

   private static <T> T getTheValue(List<?> list, Class<T> valueType) {
      JAXBElement<?> theOnlyElement = getSingleJaxbElement(list);
      return valueType.isInstance(theOnlyElement.getValue()) ? (T) theOnlyElement.getValue() : null;
   }

   private static JAXBElement<?> getSingleJaxbElement(List<?> list) {
      JAXBElement<?> theOnlyElement = null;
      Iterator i$ = list.iterator();

      while(i$.hasNext()) {
         Object obj = i$.next();
         if (obj instanceof JAXBElement) {
            if (theOnlyElement != null) {
               return null;
            }

            theOnlyElement = (JAXBElement)obj;
         }
      }

      return theOnlyElement;
   }

   private void parseAuthnStatement(List<StatementAbstractType> authnStatement) {
   }

   private void parseAdvice(AdviceType advice) {
      List<Advice> adviceList = new ArrayList();

      String source;
      ArrayList adviceAttributes;
      for(Iterator i$ = advice.getRSAAdvice().iterator(); i$.hasNext(); adviceList.add(new Advice(source, adviceAttributes))) {
         RSAAdviceType rsaAdvice = (RSAAdviceType)i$.next();
         source = rsaAdvice.getAdviceSource();
         adviceAttributes = new ArrayList();
         Object attrValues;
         String attrName;
         String friendlyName;
         if (rsaAdvice.getAttribute() != null) {
            for(Iterator i1$ = rsaAdvice.getAttribute().iterator(); i1$.hasNext(); adviceAttributes.add(new Advice.AdviceAttribute(attrName, friendlyName, (List)attrValues))) {
               AttributeType attribute = (AttributeType)i1$.next();
               attrValues = attribute.getAttributeValue();
               attrName = attribute.getName();
               friendlyName = attribute.getFriendlyName();
               if (attrValues == null) {
                  attrValues = new ArrayList();
               }
            }
         }
      }

      this._advice = Collections.unmodifiableList(adviceList);
   }

   private void parseAttributeStatement(List<StatementAbstractType> statementList) throws MalformedTokenException {
      if (statementList != null) {
         Iterator i$ = statementList.iterator();

         while(true) {
            StatementAbstractType stmt;
            do {
               if (!i$.hasNext()) {
                  return;
               }

               stmt = (StatementAbstractType)i$.next();
            } while(!(stmt instanceof AttributeStatementType));

            AttributeStatementType attrStatement = (AttributeStatementType)stmt;
            List<AttributeType> attributeList = attrStatement.getAttribute();
            List<PrincipalId> groupList = new ArrayList();
            Iterator i1$ = attributeList.iterator();

            while(i1$.hasNext()) {
               AttributeType attribute = (AttributeType)i1$.next();
               String attributeName = attribute.getName();
               if (attributeName.equals(AttributeNames.HTTP_RSA_COM_SCHEMAS_ATTR_NAMES_2009_01_GROUP_IDENTITY.value())) {
                  try {
                     groupList.addAll(parseGroup(attribute.getAttributeValue()));
                  } catch (ParserException var11) {
                     this._log.debug((String)"Cannot parse group information", (Throwable)var11);
                     throw new MalformedTokenException("Cannot parse group information", var11);
                  }

                  this._log.debug("Groups successfully extracted from token");
               } else if (attributeName.equals(AttributeNames.HTTP_VMWARE_COM_SCHEMAS_ATTR_NAMES_2011_07_IS_SOLUTION.value())) {
                  List<String> attributeValue = attribute.getAttributeValue();
                  if (null == attributeValue || 1 != attributeValue.size()) {
                     throw new MalformedTokenException("Value for attribute isSolution is not valid.");
                  }

                  this._isSolution = Boolean.parseBoolean((String)attributeValue.get(0));
                  this._log.debug("isSolution attribute parsed successfully from " + attributeValue + " to: " + this._isSolution);
               }
            }

            this._groups = Collections.unmodifiableList(groupList);
            this._log.debug("Attribute statements successfully parsed");
         }
      }
   }

   private static List<PrincipalId> parseGroup(List<String> groupList) throws ParserException {
      assert groupList != null;

      List<PrincipalId> groupResult = new ArrayList(groupList.size());
      Iterator i$ = groupList.iterator();

      while(i$.hasNext()) {
         String group = (String)i$.next();
         groupResult.add(PrincipalIdParser.parseGroupId(group));
      }

      return groupResult;
   }

   private static Schema loadSamlSchema() {
      try {
         Schema samlSchema = Util.loadXmlSchemaFromResource(SamlTokenImpl.class, "profiled-saml-schema-assertion-2.0.xsd");
         return samlSchema;
      } catch (IllegalArgumentException var1) {
         LoggerFactory.getLogger(SamlTokenImpl.class).error((String)String.format("Schema resource `%s' is missing.", "profiled-saml-schema-assertion-2.0.xsd"), (Throwable)var1);
         throw new SamlTokenImpl.DeploymentError(String.format("Schema resource `%s' is missing.", "profiled-saml-schema-assertion-2.0.xsd"));
      } catch (SAXException var2) {
         LoggerFactory.getLogger(SamlTokenImpl.class).error((String)"An error occured while loading SAML schema.", (Throwable)var2);
         throw new SamlTokenImpl.DeploymentError("An error occured while loading SAML schema.", var2);
      }
   }

   public boolean equals(Object other) {
      return other instanceof SamlToken && this.getId().equals(((SamlToken)other).getId());
   }

   public int hashCode() {
      return this.getId().hashCode();
   }

   private void checkAccessAllowed() {
      if (!this._tokenValidated.get() && !this._allowTokenAccess.get()) {
         throw new IllegalStateException("Until token signature is validated accessors cannot be used.");
      }
   }

   private static void markAssertionIdAttribute(Element assertionElement) {
      assert assertionElement != null;

      assert assertionElement.hasAttribute("ID");

      assertionElement.setIdAttribute("ID", true);
   }

   public static class TokenDelegateExImpl implements ValidatableSamlTokenEx.TokenDelegateEx {
      protected SubjectNameId _subjectNameId;
      protected PrincipalId _subject;
      protected long _delegationDate;

      public TokenDelegateExImpl(SubjectNameId subjectNameId, PrincipalId subject, long delegationDate) {
         assert subjectNameId != null;

         this._subjectNameId = subjectNameId;
         this._subject = subject;
         this._delegationDate = delegationDate;
      }

      public PrincipalId getSubject() {
         return this._subject;
      }

      public Date getDelegationDate() {
         return new Date(this._delegationDate);
      }

      public SubjectNameId getSubjectNameId() {
         return this._subjectNameId;
      }

      public String toString() {
         return String.format("TokenDelegateImpl [subject=%s, delegationDate=%s]", this._subjectNameId, this._delegationDate);
      }
   }

   public static class TokenDelegateImpl implements SamlToken.TokenDelegate {
      private final PrincipalId _subject;
      private final long _delegationDate;

      public TokenDelegateImpl(PrincipalId subject, long delegationDate) {
         assert subject != null;

         this._subject = subject;
         this._delegationDate = delegationDate;
      }

      public PrincipalId getSubject() {
         return this._subject;
      }

      public Date getDelegationDate() {
         return new Date(this._delegationDate);
      }

      public String toString() {
         return String.format("TokenDelegateImpl [subject=%s, delegationDate=%s]", this._subject, this._delegationDate);
      }
   }

   static class DeploymentError extends Error {
      private static final long serialVersionUID = -6610749680263268064L;

      public DeploymentError(String message, Throwable cause) {
         super(message, cause);
      }

      public DeploymentError(String message) {
         super(message);
      }
   }
}
