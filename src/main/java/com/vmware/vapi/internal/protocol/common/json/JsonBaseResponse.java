package com.vmware.vapi.internal.protocol.common.json;

public class JsonBaseResponse {
   private final String jsonrpc;
   private final String id;

   public JsonBaseResponse(String id) {
      this.id = id;
      this.jsonrpc = "2.0";
   }

   public String getJsonrpc() {
      return this.jsonrpc;
   }

   public String getId() {
      return this.id;
   }
}
