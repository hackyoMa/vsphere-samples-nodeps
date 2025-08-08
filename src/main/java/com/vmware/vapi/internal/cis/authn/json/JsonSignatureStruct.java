package com.vmware.vapi.internal.cis.authn.json;

import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.dsig.json.SignatureException;
import com.vmware.vapi.internal.security.SecurityUtil;
import com.vmware.vapi.saml.DefaultTokenFactory;
import com.vmware.vapi.saml.SamlToken;
import com.vmware.vapi.saml.exception.InvalidTokenException;
import java.security.cert.X509Certificate;
import java.util.Map;
import org.apache.commons.lang.Validate;

public final class JsonSignatureStruct {
   public static final String SHA256_WITH_RSA = "RS256";
   private static final Message VERIFY_ERROR = MessageFactory.getMessage("vapi.signature.verify");
   private static final DefaultTokenFactory TOKEN_FACTORY = new DefaultTokenFactory();
   private final String sigValue;
   private final SamlToken samlToken;
   private final String alg;

   public JsonSignatureStruct(String sigValue, SamlToken samlToken, String alg) {
      Validate.notNull(sigValue);
      Validate.notNull(samlToken);
      Validate.notNull(alg);
      this.sigValue = sigValue;
      this.samlToken = samlToken;
      this.alg = alg;
   }

   public String getSigValue() {
      return this.sigValue;
   }

   public SamlToken getSamlToken() {
      return this.samlToken;
   }

   public String getAlg() {
      return this.alg;
   }

   public static JsonSignatureStruct parseJsonSignatureStruct(Map<String, Object> jsonSignatureStruct, X509Certificate[] trustedRoots, long clockToleranceSec) {
      Validate.notNull(jsonSignatureStruct);
      Validate.notEmpty((Object[])trustedRoots);
      Validate.isTrue(clockToleranceSec > -1L);
      String sigValue = (String)SecurityUtil.narrowType(jsonSignatureStruct.get("value"), String.class);
      String samlToken = (String)SecurityUtil.narrowType(jsonSignatureStruct.get("samlToken"), String.class);
      String signingAlgorithm = (String)SecurityUtil.narrowType(jsonSignatureStruct.get("signatureAlgorithm"), String.class);
      if (sigValue != null && samlToken != null && signingAlgorithm != null) {
         SamlToken parsedToken;
         try {
            synchronized(TOKEN_FACTORY) {
               parsedToken = TOKEN_FACTORY.parseToken(samlToken, trustedRoots, clockToleranceSec);
            }
         } catch (InvalidTokenException var11) {
            throw new SignatureException(VERIFY_ERROR, var11);
         }

         return new JsonSignatureStruct(sigValue, parsedToken, signingAlgorithm);
      } else {
         throw new SignatureException(VERIFY_ERROR);
      }
   }
}
