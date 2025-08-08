package com.vmware.vapi.internal.protocol.common.json;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.vmware.vapi.CoreException;
import com.vmware.vapi.MessageFactory;
import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.BlobValue;
import com.vmware.vapi.data.BooleanValue;
import com.vmware.vapi.data.DataType;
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
import com.vmware.vapi.internal.security.SecurityUtil;
import com.vmware.vapi.protocol.common.json.JsonRpcDeserializer;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang.time.StopWatch;

public class JsonMsgDeserializer2 implements JsonDeserializer, JsonRpcDeserializer {
   private static final String OUTPUT = "output";
   private static final String ERROR = "error";
   private static final String PROGRESS = "progress";
   private static final String RPC_VERSION = "2.0";
   private static final String INVALID_TYPE_IN_SECURITY_CONTEXT_MSG = "Found invalid type in the security context";
   private final JsonFactory factory = new JsonFactory();

   public JsonBaseRequest requestDeserialize(String jsonRequest) throws JsonInvalidMethodParamsException, JsonInvalidRequest, JsonInvalidDataValueException, JsonInvalidMethodException, JsonParseException, IOException {
      StopWatch msgRequestDeserializerTimer = new StopWatch();
      msgRequestDeserializerTimer.start();

      Object token;
      try {
         JsonParser jp = this.factory.createParser(jsonRequest);
         Throwable var4 = null;

         try {
            String rpcVersion = null;
            String id = null;
            String jsonMethod = null;
            JsonInvokeParams jirp = null;
            jp.nextToken();

            JsonToken nextToken;
            while((nextToken = jp.nextToken()) != JsonToken.END_OBJECT && nextToken != null) {
               token = jp.getCurrentToken();
               if (token != JsonToken.FIELD_NAME) {
                  throw new JsonInvalidRequest(String.format("Received unexpected json token %s", token), id);
               }

               String jsonNode = jp.getCurrentName();
               if (jsonNode.equals("jsonrpc")) {
                  jp.nextToken();
                  rpcVersion = jp.getText();
                  if (!rpcVersion.equals("2.0")) {
                     throw new JsonInvalidRequest(String.format("Received Invalid rpc version %s", rpcVersion), id);
                  }
               } else if (jsonNode.equals("id")) {
                  jp.nextToken();
                  id = jp.getText();
               } else if (jsonNode.equals("method")) {
                  jp.nextToken();
                  jsonMethod = jp.getText();
                  if (!JsonConstants.RequestType.invoke.toString().equals(jsonMethod)) {
                     throw new JsonInvalidMethodException(id, jsonMethod, "Invalid method:" + jsonMethod);
                  }
               } else {
                  if (!jp.getText().equals("params")) {
                     throw new JsonInvalidRequest(String.format("Received unexpected jsonNode %s", jsonNode), id);
                  }

                  nextExpectedToken(jp, JsonToken.START_OBJECT);
                  nextExpectedToken(jp, JsonToken.FIELD_NAME);
                  ExecutionContext ctx = null;
                  String serviceId = null;
                  String operationId = null;
                  DataValue dv = null;

                  while((token = jp.getCurrentToken()) != JsonToken.END_OBJECT) {
                     if (token != JsonToken.FIELD_NAME) {
                        throw new JsonInvalidRequest(String.format("Received unexpected json token %s", token), id);
                     }

                     String fieldName = jp.getCurrentName();
                     if ("ctx".equals(fieldName)) {
                        jp.nextToken();
                        ctx = deserializeExCtx(jp, id);
                        jp.nextToken();
                     } else if ("serviceId".equals(fieldName)) {
                        jp.nextToken();
                        serviceId = jp.getText();
                        jp.nextToken();
                     } else if ("operationId".equals(fieldName)) {
                        jp.nextToken();
                        operationId = jp.getText();
                        jp.nextToken();
                     } else {
                        if (!"input".equals(fieldName)) {
                           throw new JsonInvalidRequest(String.format("Unexpected field in '%s' value: %s", "params", fieldName), id);
                        }

                        jp.nextToken();
                        dv = deserializeDataValue(jp);
                     }
                  }

                  verifyFieldProcessed("serviceId", serviceId, id);
                  verifyFieldProcessed("operationId", operationId, id);
                  verifyFieldProcessed("ctx", ctx, id);
                  verifyFieldProcessed("input", dv, id);
                  jirp = new JsonInvokeRequestParams2(serviceId, operationId, ctx, dv);
               }
            }

            verifyFieldProcessed("jsonrpc", rpcVersion, id);
            verifyFieldProcessed("id", id, id);
            verifyFieldProcessed("method", jsonMethod, id);
            verifyFieldProcessed("params", jirp, id);
            token = new JsonApiRequest(id, jirp);
         } catch (Throwable var31) {
            var4 = var31;
            throw var31;
         } finally {
            if (jp != null) {
               if (var4 != null) {
                  try {
                     jp.close();
                  } catch (Throwable var30) {
                     var4.addSuppressed(var30);
                  }
               } else {
                  jp.close();
               }
            }

         }
      } finally {
         msgRequestDeserializerTimer.stop();
      }

      return (JsonBaseRequest)token;
   }

   public JsonBaseResponse responseDeserialize(InputStream jsonResponse, JsonConstants.RequestType responseType) {
      try {
         JsonParser jp = this.factory.createParser(jsonResponse);
         Throwable var4 = null;

         JsonApiResponse var33;
         try {
            String rpcVersion = null;
            String id = null;
            DataValue output = null;
            ErrorValue error = null;
            jp.nextToken();

            JsonToken nextToken;
            while((nextToken = jp.nextToken()) != JsonToken.END_OBJECT && nextToken != null) {
               JsonToken token = jp.getCurrentToken();
               if (token != JsonToken.FIELD_NAME) {
                  throw toVapiCoreException(new JsonInvalidResponse(String.format("Received unexpected json token %s", token)));
               }

               String jsonNode = jp.getCurrentName();
               if ("jsonrpc".equals(jsonNode)) {
                  jp.nextToken();
                  rpcVersion = jp.getText();
                  if (!"2.0".equals(rpcVersion)) {
                     throw toVapiCoreException(new JsonInvalidResponse(String.format("Received Invalid rpc version %s", rpcVersion)));
                  }
               } else if ("id".equals(jsonNode)) {
                  jp.nextToken();
                  id = jp.getText();
               } else {
                  String fieldName;
                  if (!"result".equals(jsonNode)) {
                     if ("error".equals(jsonNode)) {
                        fieldName = null;
                        String jsonErrorMessage = null;
                        String jsonErrorData = null;
                        jp.nextToken();

                        while(jp.nextToken() != JsonToken.END_OBJECT) {
                           if (jp.getCurrentToken() != JsonToken.FIELD_NAME) {
                              throw toVapiCoreException(new JsonInvalidResponse(String.format("Received unexpected json token %s", jp.getCurrentToken())));
                           }

                           if ("code".equals(jp.getCurrentName())) {
                              jp.nextToken();
                              fieldName = jp.getText();
                           } else if ("message".equals(jp.getCurrentName())) {
                              jp.nextToken();
                              jsonErrorMessage = jp.getText();
                           } else if ("data".equals(jp.getCurrentName())) {
                              jp.nextToken();
                              jsonErrorData = jp.getText();
                           }
                        }

                        String errorMessage = "Recieved JSON-RPC 2.0 error with code:" + fieldName + " and message:" + jsonErrorMessage;
                        throw new JsonInvalidResponse(errorMessage, fieldName, jsonErrorData);
                     }

                     throw toVapiCoreException(new JsonInvalidResponse(String.format("Received unexpected jsonNode %s", jsonNode)));
                  }

                  nextExpectedToken(jp, JsonToken.START_OBJECT);
                  nextExpectedToken(jp, JsonToken.FIELD_NAME);
                  fieldName = jp.getCurrentName();
                  if ("output".equals(fieldName)) {
                     jp.nextToken();
                     output = deserializeDataValue(jp);
                  } else if ("error".equals(fieldName)) {
                     nextExpectedToken(jp, JsonToken.START_OBJECT);
                     nextExpectedToken(jp, JsonToken.FIELD_NAME);
                     error = deserializeErrorValue(jp);
                  } else if ("progress".equals(fieldName)) {
                     jp.nextToken();
                     JsonProgressResponse var13 = new JsonProgressResponse(id, deserializeDataValue(jp));
                     return var13;
                  }
               }
            }

            verifyFieldProcessed("jsonrpc", rpcVersion, id);
            verifyFieldProcessed("id", id, id);
            if (output != null && error != null) {
               throw toVapiCoreException(new JsonInvalidResponse("Received both Result and Error values"));
            }

            if (output == null && error == null) {
               throw toVapiCoreException(new JsonInvalidResponse("Both Result and Error Values are missing"));
            }

            if (output == null) {
               var33 = new JsonApiResponse(id, MethodResult.newErrorResult(error));
               return var33;
            }

            var33 = new JsonApiResponse(id, MethodResult.newResult(output));
         } catch (Throwable var28) {
            var4 = var28;
            throw var28;
         } finally {
            if (jp != null) {
               if (var4 != null) {
                  try {
                     jp.close();
                  } catch (Throwable var27) {
                     var4.addSuppressed(var27);
                  }
               } else {
                  jp.close();
               }
            }

         }

         return var33;
      } catch (JsonInvalidResponse var30) {
         throw toVapiCoreException(var30);
      } catch (JsonParseException var31) {
         throw toVapiCoreException(var31);
      } catch (IOException var32) {
         throw toVapiCoreException(var32);
      }
   }

   public DataValue deserializeDataValue(String jsonString) {
      try {
         JsonParser jp = this.factory.createParser(jsonString);
         Throwable var3 = null;

         DataValue var4;
         try {
            jp.nextToken();
            var4 = deserializeDataValue(jp);
         } catch (Throwable var14) {
            var3 = var14;
            throw var14;
         } finally {
            if (jp != null) {
               if (var3 != null) {
                  try {
                     jp.close();
                  } catch (Throwable var13) {
                     var3.addSuppressed(var13);
                  }
               } else {
                  jp.close();
               }
            }

         }

         return var4;
      } catch (IOException var16) {
         throw toVapiCoreException(var16);
      }
   }

   private static ExecutionContext deserializeExCtx(JsonParser jp, String id) throws JsonParseException, JsonInvalidMethodParamsException, IOException {
      ExecutionContext exCtx = null;
      Map<String, String> map = new HashMap();
      ExecutionContext.SecurityContext sc = null;

      while(true) {
         while(jp.nextToken() != JsonToken.END_OBJECT) {
            String fieldName = jp.getCurrentName();
            if (fieldName.equals("appCtx")) {
               jp.nextToken();

               while(jp.nextToken() != JsonToken.END_OBJECT) {
                  String key = jp.getText();
                  jp.nextToken();
                  String value = jp.getText();
                  map.put(key, value);
               }
            } else if (fieldName.equals("securityCtx")) {
               jp.nextToken();
               sc = deserializeSecurityContext(jp, id);
            }
         }

         exCtx = new ExecutionContext(new ExecutionContext.ApplicationData(map), sc);
         return exCtx;
      }
   }

   private static ExecutionContext.SecurityContext deserializeSecurityContext(JsonParser jp, String id) throws JsonParseException, JsonInvalidMethodParamsException, IOException {
      Map<String, Object> secCtxData = new HashMap();
      JsonToken currentToken = jp.getCurrentToken();
      if (currentToken != JsonToken.START_OBJECT) {
         return null;
      } else {
         jp.nextToken();

         while(currentToken != JsonToken.END_OBJECT) {
            String key = jp.getText();
            jp.nextToken();
            Object value = parseJsonObject(jp);
            secCtxData.put(key, value);
            currentToken = jp.getCurrentToken();
         }

         Object schemeId = secCtxData.get("schemeId");
         if (schemeId != null && schemeId.getClass() == String.class) {
            secCtxData.put("authn_scheme_id", schemeId);
            return SecurityUtil.createDefaultSecurityContext(secCtxData);
         } else {
            throw new JsonInvalidMethodParamsException(id, "Missing or invalid value type for 'schemeId'");
         }
      }
   }

   private static Object parseJsonObject(JsonParser jp) throws JsonParseException, IOException {
      Object value = null;
      JsonToken curr = jp.getCurrentToken();
      if (curr == JsonToken.VALUE_STRING) {
         value = jp.getText();
      } else {
         if (curr != JsonToken.START_OBJECT) {
            throw toVapiCoreException(new RuntimeException("Found invalid type in the security context"));
         }

         jp.nextToken();

         HashMap data;
         for(data = new HashMap(); curr != JsonToken.END_OBJECT; curr = jp.getCurrentToken()) {
            String key = jp.getText();
            jp.nextToken();
            Object val = parseJsonObject(jp);
            data.put(key, val);
         }

         value = data;
      }

      jp.nextToken();
      return value;
   }

   static StructValue deserializeStructValue(JsonParser jp) throws JsonParseException, IOException {
      nextExpectedToken(jp, JsonToken.START_OBJECT);
      nextExpectedToken(jp, JsonToken.FIELD_NAME);
      StructValue sv = new StructValue(jp.getCurrentName());
      nextExpectedToken(jp, JsonToken.START_OBJECT);
      jp.nextToken();

      while(jp.nextToken() != JsonToken.END_OBJECT) {
         String fieldName = jp.getCurrentName();
         sv.setField(fieldName, deserializeDataValue(jp));
      }

      nextExpectedToken(jp, JsonToken.END_OBJECT);
      jp.nextToken();
      return sv;
   }

   static ListValue deserializeListValue(JsonParser jp) throws JsonParseException, IOException {
      ListValue lv = new ListValue();
      jp.nextToken();

      while(true) {
         while(jp.getCurrentToken() != JsonToken.END_ARRAY) {
            if (jp.getCurrentToken() != JsonToken.START_OBJECT && jp.getCurrentToken() != JsonToken.START_ARRAY) {
               lv.add(deserializePrimitiveValue(jp));
            } else {
               lv.add(deserializeDataValue(jp));
            }
         }

         jp.nextToken();
         return lv;
      }
   }

   static DataValue deserializePrimitiveValue(JsonParser jp) throws JsonParseException, IOException {
      try {
         DataValue dv = null;
         if (jp.getBooleanValue()) {
            dv = BooleanValue.TRUE;
         } else {
            dv = BooleanValue.FALSE;
         }

         jp.nextToken();
         return dv;
      } catch (JsonParseException var4) {
         if (jp.getCurrentToken() == JsonToken.FIELD_NAME) {
            jp.nextValue();
         }

         JsonToken curr = jp.getCurrentToken();
         DataValue dv = null;
         if (curr == JsonToken.VALUE_NUMBER_INT) {
            dv = new IntegerValue(jp.getLongValue());
         } else if (curr == JsonToken.VALUE_NUMBER_FLOAT) {
            dv = new DoubleValue(jp.getDoubleValue());
         } else if (curr == JsonToken.VALUE_NULL) {
            dv = VoidValue.getInstance();
         } else {
            dv = new StringValue(jp.getText());
         }

         jp.nextToken();
         return (DataValue)dv;
      }
   }

   static OptionalValue deserializeOptionalValue(JsonParser jp) throws JsonParseException, IOException {
      if (jp.nextToken() == JsonToken.VALUE_NULL) {
         nextExpectedToken(jp, JsonToken.END_OBJECT);
         jp.nextToken();
         return OptionalValue.UNSET;
      } else {
         OptionalValue result = new OptionalValue(deserializeDataValue(jp));
         jp.nextToken();
         return result;
      }
   }

   static SecretValue deserializeSecretValue(JsonParser jp) throws JsonParseException, IOException {
      jp.nextToken();
      String text = jp.getText();
      nextExpectedToken(jp, JsonToken.END_OBJECT);
      jp.nextToken();
      return new SecretValue(text.toCharArray());
   }

   static BlobValue deserializeBinaryValue(JsonParser jp) throws JsonParseException, IOException {
      jp.nextToken();
      byte[] bytes = jp.getBinaryValue();
      nextExpectedToken(jp, JsonToken.END_OBJECT);
      jp.nextToken();
      return new BlobValue(bytes);
   }

   static ErrorValue deserializeErrorValue(JsonParser jp) throws JsonParseException, IOException {
      nextExpectedToken(jp, JsonToken.START_OBJECT);
      nextExpectedToken(jp, JsonToken.FIELD_NAME);
      ErrorValue val = new ErrorValue(jp.getText());
      nextExpectedToken(jp, JsonToken.START_OBJECT);
      jp.nextToken();

      while(jp.nextToken() != JsonToken.END_OBJECT) {
         String fieldName = jp.getCurrentName();
         val.setField(fieldName, deserializeDataValue(jp));
      }

      nextExpectedToken(jp, JsonToken.END_OBJECT);
      jp.nextToken();
      return val;
   }

   static DataValue deserializeDataValue(JsonParser jp) throws JsonParseException, IOException {
      if (jp.getCurrentToken() == JsonToken.START_ARRAY) {
         return deserializeListValue(jp);
      } else {
         if (jp.getCurrentToken() == JsonToken.START_OBJECT) {
            jp.nextToken();
         }

         if (jp.getCurrentToken() == JsonToken.FIELD_NAME) {
            String dataType = jp.getCurrentName();
            if (dataType.equals(DataType.STRUCTURE.getValue())) {
               return deserializeStructValue(jp);
            } else if (dataType.equals(DataType.OPTIONAL.getValue())) {
               return deserializeOptionalValue(jp);
            } else if (dataType.equals(DataType.SECRET.getValue())) {
               return deserializeSecretValue(jp);
            } else if (dataType.equals(DataType.BLOB.getValue())) {
               return deserializeBinaryValue(jp);
            } else if (dataType.equals(DataType.ERROR.getValue())) {
               return deserializeErrorValue(jp);
            } else {
               throw new JsonInvalidDataValueException("Unexpected JSON field detected: " + dataType);
            }
         } else {
            return deserializePrimitiveValue(jp);
         }
      }
   }

   static void nextExpectedToken(JsonParser jp, JsonToken expected) throws JsonParseException, IOException {
      if (jp.nextToken() != expected) {
         throw new JsonInvalidDataValueException(String.format("Expected %s JSON token but detected %s", expected, jp.getCurrentToken()));
      }
   }

   private static void verifyFieldProcessed(String fieldName, Object value, String id) throws JsonInvalidMethodParamsException {
      if (value == null) {
         throw new JsonInvalidMethodParamsException(id, "Missing node: " + fieldName);
      }
   }

   private static CoreException toVapiCoreException(Exception ex) {
      return new CoreException(MessageFactory.getMessage("vapi.json.deserialize.ioerror", ex.getMessage()), ex);
   }
}
