package com.vmware.vapi.cis.authn.json;

import com.vmware.vapi.CoreException;
import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.cis.authn.SamlAuthenticationData;
import com.vmware.vapi.cis.authn.SecurityContextFactory;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.internal.cis.authn.Signer;
import com.vmware.vapi.internal.cis.authn.json.JsonSignerImpl;
import com.vmware.vapi.internal.dsig.json.JsonCanonicalizer;
import com.vmware.vapi.internal.protocol.common.json.JsonSecurityContextSerializer;
import com.vmware.vapi.internal.util.DateTimeConverter;
import com.vmware.vapi.protocol.RequestProcessor;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang.Validate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class JsonSigningProcessor implements RequestProcessor {
   private static final String UTF8_CHARSET = "UTF-8";
   private static final Logger logger = LoggerFactory.getLogger(JsonSigningProcessor.class);
   private static final Message DECODE_ERROR = MessageFactory.getMessage("vapi.sso.signproc.decoderequest");
   private final Signer jsonSigner = new JsonSignerImpl(new JsonCanonicalizer());
   private final JsonSecurityContextSerializer scSerializer = new JsonSecurityContextSerializer();
   private final DateTimeConverter dateConverter = new DateTimeConverter();

   public byte[] process(byte[] request, Map<String, Object> metadata, RequestProcessor.Request vapiRequest) {
      Validate.notNull(request);
      Validate.notNull(metadata);
      byte[] result = request;
      Object secCtx = metadata.get("security_context");
      if (this.shouldSignRequest(secCtx)) {
         try {
            String requestStr = new String(request, "UTF-8");
            result = this.signRequest(requestStr, (ExecutionContext.SecurityContext)secCtx);
         } catch (UnsupportedEncodingException var7) {
            throw new CoreException(DECODE_ERROR);
         }
      }

      return result;
   }

   boolean shouldSignRequest(Object secCtx) {
      boolean shouldSign = false;
      if (secCtx != null && secCtx instanceof ExecutionContext.SecurityContext) {
         ExecutionContext.SecurityContext context = (ExecutionContext.SecurityContext)secCtx;
         if ("com.vmware.vapi.std.security.saml_hok_token".equals(context.getProperty("authn_scheme_id"))) {
            SamlAuthenticationData sc = SecurityContextFactory.parseSamlSecurityContext(context);
            shouldSign = sc.getSamlToken() != null && sc.getPrivateKey() != null;
         }
      }

      return shouldSign;
   }

   private byte[] signRequest(String jsonRequest, ExecutionContext.SecurityContext secCtx) throws UnsupportedEncodingException {
      assert jsonRequest != null && secCtx != null;

      logger.debug("Signing the request");
      Map<String, Object> secCtxMap = new HashMap();
      secCtxMap.put("schemeId", "com.vmware.vapi.std.security.saml_hok_token");
      secCtxMap.put("timestamp", this.createTimestamp(10));
      secCtxMap.put("signatureAlgorithm", "RS256");
      String signRequest = this.scSerializer.serializeSecurityContext((Map)secCtxMap, jsonRequest);
      SamlAuthenticationData sc = SecurityContextFactory.parseSamlSecurityContext(secCtx);
      String signature = this.jsonSigner.sign(signRequest, sc.getSamlToken(), sc.getPrivateKey());
      Map<String, String> scSigValue = new HashMap();
      scSigValue.put("value", signature);
      scSigValue.put("samlToken", sc.getSamlToken().toXml());
      secCtxMap.put("signature", scSigValue);
      jsonRequest = this.scSerializer.serializeSecurityContext((Map)secCtxMap, jsonRequest);
      return jsonRequest.getBytes("UTF-8");
   }

   private Map<String, String> createTimestamp(int offset) {
      Calendar cal = Calendar.getInstance();
      Map<String, String> ts = new HashMap();
      ts.put("created", this.dateConverter.toStringValue(cal));
      cal.add(12, offset);
      ts.put("expires", this.dateConverter.toStringValue(cal));
      return ts;
   }
}
