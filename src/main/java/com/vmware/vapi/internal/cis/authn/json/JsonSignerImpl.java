package com.vmware.vapi.internal.cis.authn.json;

import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.dsig.json.SignatureException;
import com.vmware.vapi.dsig.json.StsTrustChain;
import com.vmware.vapi.internal.cis.authn.Signer;
import com.vmware.vapi.internal.dsig.json.Canonicalizer;
import com.vmware.vapi.internal.dsig.json.Verifier;
import com.vmware.vapi.internal.protocol.common.json.JsonSecurityContextSerializer;
import com.vmware.vapi.saml.ConfirmationType;
import com.vmware.vapi.saml.SamlToken;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.cert.X509Certificate;
import java.util.Map;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang.Validate;

public final class JsonSignerImpl implements Signer, Verifier {
   private static final String UTF_8 = "UTF-8";
   private static final String SHA256_WITH_RSA = "SHA256withRSA";
   private static final Message SIGN_ERROR = MessageFactory.getMessage("vapi.signature.sign");
   private static final Message VERIFY_ERROR = MessageFactory.getMessage("vapi.signature.verify");
   private static final Message HOK_ERROR = MessageFactory.getMessage("vapi.signature.hokexpected");
   private final Canonicalizer jsonCanonicalizer;
   private final StsTrustChain stsTrustChain;
   private final JsonSecurityContextSerializer deserializer;

   public JsonSignerImpl(Canonicalizer jsonCanonicalizer) {
      this(jsonCanonicalizer, (StsTrustChain)null);
   }

   public JsonSignerImpl(Canonicalizer jsonCanonicalizer, StsTrustChain stsTrustChain) {
      this.deserializer = new JsonSecurityContextSerializer();
      Validate.notNull(jsonCanonicalizer);
      this.jsonCanonicalizer = jsonCanonicalizer;
      this.stsTrustChain = stsTrustChain;
   }

   public String sign(String jsonMessage, SamlToken token, PrivateKey privateKey) {
      Validate.notNull(jsonMessage);
      Validate.notNull(token);
      if (!token.getConfirmationType().equals(ConfirmationType.HOLDER_OF_KEY)) {
         throw new SignatureException(HOK_ERROR);
      } else {
         Validate.notNull(privateKey);

         try {
            String signatureValue = this.sign(this.jsonCanonicalizer.asCanonicalString(jsonMessage), privateKey);
            return signatureValue;
         } catch (InvalidKeyException var6) {
            throw new SignatureException(SIGN_ERROR, var6);
         } catch (NoSuchAlgorithmException var7) {
            throw new SignatureException(SIGN_ERROR, var7);
         } catch (java.security.SignatureException var8) {
            throw new SignatureException(SIGN_ERROR, var8);
         }
      }
   }

   public boolean verifySignature(String jsonMessage, Map<String, Object> signature, long clockToleranceSec) {
      Validate.notNull(jsonMessage);
      Validate.notNull(signature);
      Validate.isTrue(clockToleranceSec > -1L);
      if (this.stsTrustChain == null) {
         throw new IllegalStateException("STS trust chain retriever not set");
      } else {
         String message = this.stripSignature(jsonMessage);

         try {
            JsonSignatureStruct jsonSignature = JsonSignatureStruct.parseJsonSignatureStruct(signature, this.stsTrustChain.getStsTrustChain(), clockToleranceSec);
            if (!jsonSignature.getAlg().equalsIgnoreCase("RS256")) {
               throw new SignatureException(MessageFactory.getMessage("vapi.signature.unknowndsigalg", jsonSignature.getAlg()));
            } else {
               return this.verify(jsonSignature.getSamlToken().getConfirmationCertificate(), this.jsonCanonicalizer.asCanonicalString(message), jsonSignature.getSigValue());
            }
         } catch (InvalidKeyException var7) {
            throw new SignatureException(VERIFY_ERROR, var7);
         } catch (NoSuchAlgorithmException var8) {
            throw new SignatureException(VERIFY_ERROR, var8);
         } catch (java.security.SignatureException var9) {
            throw new SignatureException(VERIFY_ERROR, var9);
         }
      }
   }

   private String sign(String payload, PrivateKey privateKey) throws NoSuchAlgorithmException, InvalidKeyException, java.security.SignatureException {
      assert payload != null;

      assert privateKey != null;

      Signature rsa = Signature.getInstance("SHA256withRSA");
      rsa.initSign(privateKey);

      try {
         rsa.update(payload.getBytes("UTF-8"));
      } catch (UnsupportedEncodingException var5) {
         throw new SignatureException(SIGN_ERROR, var5);
      }

      return Base64.encodeBase64String(rsa.sign());
   }

   private boolean verify(X509Certificate certificate, String jsonMessage, String b64Signature) throws NoSuchAlgorithmException, InvalidKeyException, java.security.SignatureException {
      assert certificate != null;

      assert jsonMessage != null;

      assert b64Signature != null;

      Signature rsa = Signature.getInstance("SHA256withRSA");
      rsa.initVerify(certificate);

      try {
         rsa.update(jsonMessage.getBytes("UTF-8"));
      } catch (UnsupportedEncodingException var6) {
         throw new SignatureException(VERIFY_ERROR, var6);
      }

      return rsa.verify(Base64.decodeBase64(b64Signature));
   }

   private String stripSignature(String jsonMessage) {
      assert jsonMessage != null;

      return this.deserializer.removeSignature(jsonMessage);
   }
}
