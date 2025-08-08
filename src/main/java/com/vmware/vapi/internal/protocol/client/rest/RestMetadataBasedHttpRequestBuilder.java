package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.data.DataType;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.OptionalValue;
import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.protocol.client.rpc.http.Utils;
import com.vmware.vapi.internal.protocol.common.http.UrlUtil;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.lang.Validate;

public class RestMetadataBasedHttpRequestBuilder {
   private final OperationRestMetadata restMetadata;
   private final UrlUtil urlUtils;

   public RestMetadataBasedHttpRequestBuilder(OperationRestMetadata restMetadata, UrlUtil urlUtil) {
      Validate.notNull(urlUtil);
      Validate.notNull(restMetadata);
      this.urlUtils = urlUtil;
      this.restMetadata = restMetadata;
   }

   public String buildUrlPath(StructValue input) {
      Validate.notNull(input);
      Map<String, String> pathVariablesToFieldNames = this.restMetadata.getPathVariablesToFieldNames();
      Map<String, String> pathParams = this.extractParams(input, pathVariablesToFieldNames, false, true);
      String path = this.urlUtils.replacePathVariables(this.restMetadata.getUrlTemplate(), pathParams);
      Map<String, String> requestParams = this.extractParams(input, this.restMetadata.getRequestParamsToFieldNames(), true, false);
      String queryString = this.urlUtils.encodeQuery(requestParams);
      return Utils.appendQueryToPath(path, queryString);
   }

   public String buildAbsoluteTargetUrl(StructValue input, String baseUrl) {
      Validate.notNull(baseUrl);
      return this.urlUtils.joinUrls(baseUrl, this.buildUrlPath(input));
   }

   public DataValue getRequestBodyValue(StructValue input) {
      Validate.notNull(input);
      return this.restMetadata.getRequestBodyFieldName() != null ? input.getField(this.restMetadata.getRequestBodyFieldName()) : null;
   }

   public Map<String, List<String>> buildHeaders(StructValue input) {
      Validate.notNull(input);
      Map<String, List<String>> headers = new HashMap(this.restMetadata.getFixedHeaders());
      Map<String, String> requestHeaders = this.extractParams(input, this.restMetadata.getRequestHeadersToFieldNames(), true, false);
      Iterator i$ = requestHeaders.entrySet().iterator();

      while(i$.hasNext()) {
         Entry<String, String> header = (Entry)i$.next();
         Utils.addListEntryToMapOfLists(header.getKey(), header.getValue(), headers);
      }

      String accept = this.restMetadata.getAccept();
      if (accept != null) {
         Utils.addListEntryToMapOfLists("Accept", accept, headers);
      }

      String contentType = this.restMetadata.getContentType();
      if (contentType != null) {
         Utils.addListEntryToMapOfLists("Content-Type", contentType, headers);
      }

      return headers;
   }

   private Map<String, String> extractParams(StructValue input, Map<String, String> paramsToFieldNames, boolean allowOptional, boolean urlEncodeValues) {
      Map<String, String> result = new HashMap();
      Iterator i$ = paramsToFieldNames.entrySet().iterator();

      while(i$.hasNext()) {
         Entry<String, String> paramToFieldName = (Entry)i$.next();
         String fieldName = (String)paramToFieldName.getValue();
         if (input.hasField(fieldName)) {
            DataValue fieldValue = input.getField(fieldName);
            fieldValue = unwrapOptionalValue(fieldValue);
            String name = (String)paramToFieldName.getKey();
            if (fieldValue == null) {
               if (!allowOptional) {
                  throw new IllegalArgumentException(MessageFormat.format("Field {0} cannot be null", name));
               }
            } else {
               switch(fieldValue.getType()) {
               case STRING:
               case BOOLEAN:
               case INTEGER:
                  String value = fieldValue.toString();
                  result.put(name, urlEncodeValues ? this.urlUtils.encodeUrlPath(value) : value);
                  break;
               case DOUBLE:
               default:
                  String msg = String.format("Unsupported type of value of path, query or header variable: %s . Only String, Boolean and Integer are supported.", fieldValue.getType().toString());
                  throw new IllegalArgumentException(msg);
               }
            }
         }
      }

      return result;
   }

   private static DataValue unwrapOptionalValue(DataValue value) {
      return value != null && value.getType() == DataType.OPTIONAL ? unwrapOptionalValue(((OptionalValue)value).getValue()) : value;
   }
}
