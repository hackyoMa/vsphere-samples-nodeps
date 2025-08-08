package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.data.StructValue;
import com.vmware.vapi.internal.protocol.client.rpc.HttpRequest;
import java.util.List;
import java.util.Map;

public class DefaultRequestBuilder implements RequestBuilder {
   private final RestMetadataBasedHttpRequestBuilder httpRequestBuilder;
   private final OperationRestMetadata operationMetadata;
   private final String baseUrl;

   public DefaultRequestBuilder(RestMetadataBasedHttpRequestBuilder httpRequestBuilder, OperationRestMetadata operationRestMetadata, String baseUrl) {
      this.httpRequestBuilder = httpRequestBuilder;
      this.operationMetadata = operationRestMetadata;
      this.baseUrl = baseUrl;
   }

   public String buildUrl(StructValue input) {
      return this.httpRequestBuilder.buildAbsoluteTargetUrl(input, this.baseUrl);
   }

   public HttpRequest.HttpMethod getMethod() {
      return this.operationMetadata.getMethod();
   }

   public Map<String, List<String>> buildHeaders(StructValue input) {
      return this.httpRequestBuilder.buildHeaders(input);
   }

   public byte[] buildBody(StructValue input) {
      return null;
   }

   protected RestMetadataBasedHttpRequestBuilder getHttpRequestBuilder() {
      return this.httpRequestBuilder;
   }
}
