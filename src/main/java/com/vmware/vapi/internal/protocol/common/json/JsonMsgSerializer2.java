package com.vmware.vapi.internal.protocol.common.json;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import com.vmware.vapi.CoreException;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.BlobValue;
import com.vmware.vapi.data.BooleanValue;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.DoubleValue;
import com.vmware.vapi.data.ErrorValue;
import com.vmware.vapi.data.IntegerValue;
import com.vmware.vapi.data.ListValue;
import com.vmware.vapi.data.OptionalValue;
import com.vmware.vapi.data.SecretValue;
import com.vmware.vapi.data.StringValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.data.VoidValue;
import com.vmware.vapi.internal.dsig.json.CanonicalizationUtil;
import com.vmware.vapi.protocol.common.json.JsonRpcSerializer;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JsonMsgSerializer2 implements JsonSerializer, JsonRpcSerializer {
   private static final Logger logger = LoggerFactory.getLogger(JsonMsgSerializer2.class);
   private static SimpleModule module = new SimpleModule("vAPI", new Version(0, 1, 0, (String)null, (String)null, (String)null));
   private static final String METHOD_RESULT_OUTPUT = "output";
   private static final String METHOD_RESULT_ERROR = "error";
   private final ObjectMapper mapper = new ObjectMapper();

   public JsonMsgSerializer2() {
      this.mapper.registerModule(module);
   }

   public byte[] serialize(Object object) {
      try {
         return this.mapper.writeValueAsBytes(object);
      } catch (IOException var3) {
         logger.error((String)"Failed to serialize JSON request", (Throwable)var3);
         throw toVapiCoreException(var3);
      }
   }

   public String serializeDataValue(DataValue dataValue) {
      return this.serializeToString(dataValue);
   }

   public String serializeToString(Object object) {
      ObjectMapper mapper = new ObjectMapper();
      mapper.registerModule(module);

      try {
         return mapper.writeValueAsString(object);
      } catch (IOException var4) {
         logger.error((String)"Failed to serialize JSON request", (Throwable)var4);
         throw toVapiCoreException(var4);
      }
   }

   private static CoreException toVapiCoreException(Exception ex) {
      return new CoreException(MessageFactory.getMessage("vapi.json.serialize.ioerror", ex.getMessage()), ex);
   }

   static {
      module.addSerializer(new JsonMsgSerializer2.VoidValueSerializer());
      module.addSerializer(new JsonMsgSerializer2.BooleanValueSerializer());
      module.addSerializer(new JsonMsgSerializer2.IntegerValueSerializer());
      module.addSerializer(new JsonMsgSerializer2.DoubleValueSerializer());
      module.addSerializer(new JsonMsgSerializer2.StringValueSerializer());
      module.addSerializer(new JsonMsgSerializer2.BlobValueSerializer());
      module.addSerializer(new JsonMsgSerializer2.OptionalValueSerializer());
      module.addSerializer(new JsonMsgSerializer2.ListValueSerializer());
      module.addSerializer(new JsonMsgSerializer2.StructValueSerializer());
      module.addSerializer(new JsonMsgSerializer2.SecretValueSerializer());
      module.addSerializer(new JsonMsgSerializer2.BooleanValueSerializer());
      module.addSerializer(new JsonMsgSerializer2.ErrorValueSerializer());
      module.addSerializer(new JsonMsgSerializer2.MethodResultSerializer());
      module.addSerializer(new JsonMsgSerializer2.AppContextSerializer());
      module.addSerializer(new JsonMsgSerializer2.ApiRequestSerializer());
      module.addSerializer(new JsonMsgSerializer2.ApiResponseSerializer());
      module.addSerializer(new JsonMsgSerializer2.JsonErrorSerializer());
   }

   private static class JsonErrorSerializer extends StdSerializer<JsonError> {
      public JsonErrorSerializer() {
         super(JsonError.class);
      }

      public void serialize(JsonError error, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeStartObject();
         jgen.writeNumberField("code", error.getCode());
         jgen.writeStringField("message", error.getMessage());
         if (error.getData() != null) {
            jgen.writeStringField("data", error.getData());
         }

         jgen.writeEndObject();
      }
   }

   private static class ApiResponseSerializer extends StdSerializer<JsonApiResponse> {
      public ApiResponseSerializer() {
         super(JsonApiResponse.class);
      }

      public void serialize(JsonApiResponse response, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeStartObject();
         jgen.writeStringField("jsonrpc", "2.0");
         jgen.writeStringField("id", response.getId());
         jgen.writeObjectField("result", response.getResult());
      }
   }

   private static class ApiRequestSerializer extends StdSerializer<JsonApiRequest> {
      public ApiRequestSerializer() {
         super(JsonApiRequest.class);
      }

      public void serialize(JsonApiRequest request, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeStartObject();
         jgen.writeStringField("jsonrpc", "2.0");
         jgen.writeStringField("id", request.getId());
         jgen.writeStringField("method", request.getMethod());
         JsonInvokeRequestParams2 params = (JsonInvokeRequestParams2)request.getParams();
         jgen.writeFieldName("params");
         jgen.writeStartObject();
         jgen.writeStringField("serviceId", params.getServiceId());
         jgen.writeStringField("operationId", params.getOperationId());
         jgen.writeObjectField("ctx", params.getCtx());
         jgen.writeObjectField("input", params.getInput());
         jgen.writeEndObject();
         jgen.writeEndObject();
      }
   }

   private static class AppContextSerializer extends StdSerializer<ExecutionContext> {
      private static final String APP_CTX = "appCtx";

      public AppContextSerializer() {
         super(ExecutionContext.class);
      }

      public void serialize(ExecutionContext ctx, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeStartObject();
         ExecutionContext.ApplicationData additionalRequestData = ctx.retrieveApplicationData();
         if (additionalRequestData != null) {
            provider.defaultSerializeField("appCtx", additionalRequestData.getAllProperties(), jgen);
         } else {
            provider.defaultSerializeField("appCtx", Collections.emptyMap(), jgen);
         }

         jgen.writeEndObject();
      }
   }

   private static class MethodResultSerializer extends StdSerializer<MethodResult> {
      public MethodResultSerializer() {
         super(MethodResult.class);
      }

      public void serialize(MethodResult methodResult, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         DataValue output = methodResult.getOutput();
         ErrorValue error = methodResult.getError();
         jgen.writeStartObject();
         if (null != output) {
            provider.defaultSerializeField("output", output, jgen);
         } else if (null != error) {
            provider.defaultSerializeField("error", error, jgen);
         }

         jgen.writeEndObject();
      }
   }

   private static class SecretValueSerializer extends StdSerializer<SecretValue> {
      public SecretValueSerializer() {
         super(SecretValue.class);
      }

      public void serialize(SecretValue value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeStartObject();
         jgen.writeStringField(value.getType().getValue(), new String(value.getValue()));
         jgen.writeEndObject();
      }
   }

   private static class ErrorValueSerializer extends StdSerializer<ErrorValue> {
      public ErrorValueSerializer() {
         super(ErrorValue.class);
      }

      public void serialize(ErrorValue error, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeStartObject();
         jgen.writeObjectFieldStart(error.getType().getValue());
         jgen.writeObjectField(error.getName(), error.getFields());
         jgen.writeEndObject();
         jgen.writeEndObject();
      }
   }

   private static class StructValueSerializer extends StdSerializer<StructValue> {
      public StructValueSerializer() {
         super(StructValue.class);
      }

      public void serialize(StructValue value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeStartObject();
         jgen.writeObjectFieldStart(value.getType().getValue());
         jgen.writeObjectField(value.getName(), value.getFields());
         jgen.writeEndObject();
         jgen.writeEndObject();
      }
   }

   private static class ListValueSerializer extends StdSerializer<ListValue> {
      public ListValueSerializer() {
         super(ListValue.class);
      }

      public void serialize(ListValue value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeStartArray();
         Iterator i$ = value.getList().iterator();

         while(i$.hasNext()) {
            DataValue serializeValue = (DataValue)i$.next();
            jgen.writeObject(serializeValue);
         }

         jgen.writeEndArray();
      }
   }

   private static class OptionalValueSerializer extends StdSerializer<OptionalValue> {
      public OptionalValueSerializer() {
         super(OptionalValue.class);
      }

      public void serialize(OptionalValue value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeStartObject();
         jgen.writeFieldName(value.getType().getValue());
         if (value.isSet()) {
            jgen.writeObject(value.getValue());
         } else {
            jgen.writeNull();
         }

         jgen.writeEndObject();
      }
   }

   private static class BlobValueSerializer extends StdSerializer<BlobValue> {
      public BlobValueSerializer() {
         super(BlobValue.class);
      }

      public void serialize(BlobValue value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeStartObject();
         provider.defaultSerializeField(value.getType().getValue(), value.getValue(), jgen);
         jgen.writeEndObject();
      }
   }

   private static class StringValueSerializer extends StdSerializer<StringValue> {
      public StringValueSerializer() {
         super(StringValue.class);
      }

      public void serialize(StringValue value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeString(value.getValue());
      }
   }

   private static class DoubleValueSerializer extends StdSerializer<DoubleValue> {
      public DoubleValueSerializer() {
         super(DoubleValue.class);
      }

      public void serialize(DoubleValue value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeNumber(CanonicalizationUtil.canonicalizeDouble(value.getValue()));
      }
   }

   private static class IntegerValueSerializer extends StdSerializer<IntegerValue> {
      public IntegerValueSerializer() {
         super(IntegerValue.class);
      }

      public void serialize(IntegerValue value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeNumber(value.getValue());
      }
   }

   private static class BooleanValueSerializer extends StdSerializer<BooleanValue> {
      public BooleanValueSerializer() {
         super(BooleanValue.class);
      }

      public void serialize(BooleanValue value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeBoolean(value.getValue());
      }
   }

   private static class VoidValueSerializer extends StdSerializer<VoidValue> {
      public VoidValueSerializer() {
         super(VoidValue.class);
      }

      public void serialize(VoidValue value, JsonGenerator jgen, SerializerProvider provider) throws IOException {
         jgen.writeNull();
      }
   }
}
