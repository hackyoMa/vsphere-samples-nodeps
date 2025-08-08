package com.vmware.vapi.internal.protocol.common.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.dsig.json.SignatureException;
import java.io.IOException;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang.Validate;

public final class JsonSecurityContextSerializer {
   public static final int TS_DEF_OFFSET = 10;
   private static final Message SERIALIZATION_ERROR = MessageFactory.getMessage("vapi.signature.serialization");
   private static final String SEC_CTX_NAME = "securityCtx";
   private static final Pattern EXEC_CTX_REGEXP = Pattern.compile("\"ctx\"\\s*:\\s*\\{");
   private static final String JSON_OBJ_DELIM = ":";
   private static final String QUOT = "\"";
   private static final ObjectMapper jsonMapper = new ObjectMapper();

   public String serializeSecurityContext(Map<String, Object> securityContext, String request) {
      return this.serializeSecurityContext(this.toJsonString(securityContext), request);
   }

   public String removeSignature(String request) {
      Validate.notNull(request);
      JsonNode requestTree = parseToTree(request);
      JsonNode secCtx = requestTree.findPath("securityCtx");
      ((ObjectNode)secCtx).remove("signature");
      return this.toJsonString(requestTree);
   }

   private String serializeSecurityContext(String securityContext, String request) {
      Validate.notNull(securityContext);
      Validate.notNull(request);
      StringBuilder result = new StringBuilder();
      int pos = this.findEndPosition(request, EXEC_CTX_REGEXP);
      StringBuilder secCtx = new StringBuilder();
      this.quote(secCtx, "securityCtx").append(":");
      secCtx.append(securityContext);
      result.append(request.substring(0, pos)).append(secCtx.toString()).append(",").append(request.substring(pos));
      return result.toString();
   }

   private static JsonNode parseToTree(String message) {
      if (message == null) {
         return null;
      } else {
         try {
            JsonNode root = jsonMapper.readTree(message);
            return root;
         } catch (IOException var3) {
            throw new SignatureException(SERIALIZATION_ERROR, var3);
         }
      }
   }

   private StringBuilder quote(StringBuilder builder, String value) {
      assert builder != null;

      assert value != null;

      return builder.append("\"").append(value).append("\"");
   }

   public String toJsonString(Object ctx) {
      try {
         return jsonMapper.writeValueAsString(ctx);
      } catch (IOException var3) {
         throw new SignatureException(SERIALIZATION_ERROR, var3);
      }
   }

   private int findEndPosition(String request, Pattern regexp) {
      assert request != null;

      assert regexp != null;

      Matcher m = regexp.matcher(request);
      return m.find() ? m.end() : -1;
   }
}
