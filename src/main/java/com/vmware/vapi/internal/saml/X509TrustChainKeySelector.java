package com.vmware.vapi.internal.saml;

import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertStore;
import java.security.cert.Certificate;
import java.security.cert.CollectionCertStoreParameters;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathBuilderResult;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.xml.crypto.AlgorithmMethod;
import javax.xml.crypto.KeySelector;
import javax.xml.crypto.KeySelectorException;
import javax.xml.crypto.KeySelectorResult;
import javax.xml.crypto.XMLCryptoContext;
import javax.xml.crypto.KeySelector.Purpose;
import javax.xml.crypto.dsig.keyinfo.KeyInfo;
import javax.xml.crypto.dsig.keyinfo.X509Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class X509TrustChainKeySelector extends KeySelector {
   private static final String BUILDER_PROVIDER_PKIX = "PKIX";
   private static final String CERTSTORE_PROVIDER_COLLECTION = "Collection";
   private static final String UNRECOGNIZED_DS_KEYINFO = "Unrecognized <ds:KeyInfo> element";
   private final Logger _log = LoggerFactory.getLogger(X509TrustChainKeySelector.class);
   private final Set<TrustAnchor> _trustAnchors;

   public X509TrustChainKeySelector(X509Certificate... trustedRoots) {
      checkCtorArgsNotNull(trustedRoots);
      this._trustAnchors = new HashSet();
      X509Certificate[] arr$ = trustedRoots;
      int len$ = trustedRoots.length;

      for(int i$ = 0; i$ < len$; ++i$) {
         X509Certificate cert = arr$[i$];
         this._trustAnchors.add(new TrustAnchor(cert, (byte[])null));
      }

   }

   public KeySelectorResult select(KeyInfo keyInfo, Purpose purpose, AlgorithmMethod method, XMLCryptoContext context) throws KeySelectorException {
      if (purpose != Purpose.VERIFY) {
         this._log.warn("Incorrect usage: this selector only returns verification keys");
         return this.fixedKeyResult((Key)null);
      } else {
         List<X509Certificate> keyInfoCertificates = this.extractCertificateList(keyInfo);
         if (keyInfoCertificates.isEmpty()) {
            return this._trustAnchors.size() == 1 ? this.fixedKeyResult(((TrustAnchor)this._trustAnchors.iterator().next()).getTrustedCert().getPublicKey()) : this.fixedKeyResult((Key)null);
         } else {
            X509Certificate signingCertificate = (X509Certificate)keyInfoCertificates.get(0);
            return this.verifyTrustedPathExists(signingCertificate, keyInfoCertificates) ? this.fixedKeyResult(signingCertificate.getPublicKey()) : this.fixedKeyResult((Key)null);
         }
      }
   }

   private List<X509Certificate> extractCertificateList(KeyInfo keyInfo) {
      if (keyInfo == null) {
         return Collections.emptyList();
      } else if (keyInfo.getContent().size() == 1 && keyInfo.getContent().get(0) instanceof X509Data) {
         X509Data x509Data = (X509Data)keyInfo.getContent().get(0);
         List x509Certificates = x509Data.getContent();
         ArrayList extracted = new ArrayList();
         Iterator i$ = x509Certificates.iterator();

         while(i$.hasNext()) {
            Object cert = i$.next();
            if (cert instanceof X509Certificate) {
               extracted.add((X509Certificate)cert);
            }
         }

         return extracted;
      } else {
         this._log.info("Unrecognized <ds:KeyInfo> element: should have just one child of type <ds:X509Data>");
         return Collections.emptyList();
      }
   }

   private boolean verifyTrustedPathExists(X509Certificate target, Collection<X509Certificate> nodes) throws KeySelectorException {
      try {
         CertPathBuilder pathBuilder = CertPathBuilder.getInstance("PKIX");
         CertStore builderStore = CertStore.getInstance("Collection", new CollectionCertStoreParameters(nodes));
         X509CertSelector certSelector = new X509CertSelector();
         certSelector.setCertificate(target);
         PKIXBuilderParameters buildParams = new PKIXBuilderParameters(this._trustAnchors, certSelector);
         buildParams.addCertStore(builderStore);
         buildParams.setRevocationEnabled(false);
         CertPathBuilderResult builderResult = pathBuilder.build(buildParams);
         if (this._log.isDebugEnabled()) {
            this.dumpPathBuilderResult((PKIXCertPathBuilderResult)builderResult);
         }

         return true;
      } catch (CertPathBuilderException var8) {
         this._log.info((String)("Failed to find trusted path to signing certificate <" + target.getSubjectX500Principal().getName() + ">"), (Throwable)var8);
         return false;
      } catch (GeneralSecurityException var9) {
         String message = "Couldnt't create standard security object. Possibly non-compliant underlying Java implementation.";
         this._log.error((String)message, (Throwable)var9);
         throw new KeySelectorException(message, var9);
      }
   }

   private KeySelectorResult fixedKeyResult(final Key key) {
      return new KeySelectorResult() {
         public Key getKey() {
            return key;
         }
      };
   }

   private void dumpPathBuilderResult(PKIXCertPathBuilderResult builderResult) {
      StringBuilder message = new StringBuilder("Trusted path found: ");
      Iterator i$ = builderResult.getCertPath().getCertificates().iterator();

      while(i$.hasNext()) {
         Certificate cert = (Certificate)i$.next();
         message.append('<').append(((X509Certificate)cert).getSubjectX500Principal().getName()).append("> -> ");
      }

      message.append('<').append(builderResult.getTrustAnchor().getTrustedCert().getSubjectX500Principal().getName()).append('>');
      this._log.debug(message.toString());
   }

   private static void checkCtorArgsNotNull(X509Certificate[] certs) {
      if (certs != null && certs.length != 0) {
         X509Certificate[] arr$ = certs;
         int len$ = certs.length;

         for(int i$ = 0; i$ < len$; ++i$) {
            X509Certificate cert = arr$[i$];
            if (cert == null) {
               throw new IllegalArgumentException("Expected certificate, but got null");
            }
         }

      } else {
         throw new IllegalArgumentException("Expected one or more trusted certificates, but got null");
      }
   }
}
