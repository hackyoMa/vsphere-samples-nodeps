package com.vmware.vapi.internal.protocol.common.json;

public class JsonBaseRequest {
   private final String jsonrpc;
   private final String id;
   private final String method;

   public JsonBaseRequest(String id, JsonConstants.RequestType method) {
      this.id = id;
      this.method = method.toString();
      this.jsonrpc = "2.0";
   }

   public String getJsonrpc() {
      return this.jsonrpc;
   }

   public String getId() {
      return this.id;
   }

   public String getMethod() {
      return this.method;
   }
}
