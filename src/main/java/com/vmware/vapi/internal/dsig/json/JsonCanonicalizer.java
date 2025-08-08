package com.vmware.vapi.internal.dsig.json;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.node.DoubleNode;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import com.vmware.vapi.Message;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.dsig.json.SignatureException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.Map.Entry;
import org.apache.commons.lang.Validate;

public final class JsonCanonicalizer implements Canonicalizer {
   private static final Message CANONICALIZATION_ERROR = MessageFactory.getMessage("vapi.signature.canonicalization");

   public String asCanonicalString(String message) {
      Validate.notNull(message);
      ObjectMapper m = new ObjectMapper();
      SimpleModule module = new SimpleModule("Custom serializer", new Version(1, 0, 0, (String)null, (String)null, (String)null));
      module.addSerializer(new JsonCanonicalizer.DoubleSerializer());
      m.registerModule(module);
      JsonNode root = this.parseToTree(message, m);
      Object canonicalizedForm = root;
      if (root.isObject()) {
         canonicalizedForm = this.canonicalizeObject(root);
      } else if (root.isArray()) {
         canonicalizedForm = this.canonicalizeArray(root);
      }

      return this.serializeToString(m, canonicalizedForm);
   }

   private TreeMap<String, Object> canonicalizeObject(JsonNode jsonObject) {
      assert jsonObject != null;

      TreeMap<String, Object> sorted = new TreeMap();
      Iterator fieldsIterator = jsonObject.fields();

      while(fieldsIterator.hasNext()) {
         Entry<String, JsonNode> nextField = (Entry)fieldsIterator.next();
         String key = (String)nextField.getKey();
         JsonNode value = (JsonNode)nextField.getValue();
         if (value.isArray()) {
            sorted.put(key, this.canonicalizeArray(value));
         } else if (value.isObject()) {
            sorted.put(key, this.canonicalizeObject(value));
         } else {
            sorted.put(key, value);
         }
      }

      return sorted;
   }

   private List<Object> canonicalizeArray(JsonNode jsonArray) {
      assert jsonArray != null;

      List<Object> sorted = new ArrayList();
      Iterator i$ = jsonArray.iterator();

      while(i$.hasNext()) {
         JsonNode element = (JsonNode)i$.next();
         if (element.isArray()) {
            sorted.add(this.canonicalizeArray(element));
         } else if (element.isObject()) {
            sorted.add(this.canonicalizeObject(element));
         } else {
            sorted.add(element);
         }
      }

      return sorted;
   }

   private String serializeToString(ObjectMapper mapper, Object canonicalizedForm) {
      assert mapper != null && canonicalizedForm != null;

      try {
         String result = mapper.writeValueAsString(canonicalizedForm);
         return result;
      } catch (JsonGenerationException var5) {
         throw new SignatureException(CANONICALIZATION_ERROR, var5);
      } catch (JsonMappingException var6) {
         throw new SignatureException(CANONICALIZATION_ERROR, var6);
      } catch (IOException var7) {
         throw new SignatureException(CANONICALIZATION_ERROR, var7);
      }
   }

   private JsonNode parseToTree(String message, ObjectMapper mapper) {
      assert message != null && mapper != null;

      try {
         JsonNode root = mapper.readTree(message);
         return root;
      } catch (IOException var5) {
         throw new SignatureException(CANONICALIZATION_ERROR, var5);
      }
   }

   private static final class DoubleSerializer extends StdSerializer<DoubleNode> {
      protected DoubleSerializer() {
         super(DoubleNode.class);
      }

      public void serialize(DoubleNode value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         double doubleValue = value.asDouble();
         jgen.writeNumber(CanonicalizationUtil.canonicalizeDouble(doubleValue));
      }
   }
}
