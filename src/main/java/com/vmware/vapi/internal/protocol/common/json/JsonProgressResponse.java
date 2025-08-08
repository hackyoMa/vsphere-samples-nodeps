package com.vmware.vapi.internal.protocol.common.json;

import com.vmware.vapi.data.DataValue;

public final class JsonProgressResponse extends JsonBaseResponse {
   private final JsonProgressResponse.JsonProgress result;

   public JsonProgressResponse(String id, DataValue progress) {
      super(id);
      this.result = new JsonProgressResponse.JsonProgress(progress);
   }

   public JsonProgressResponse.JsonProgress getResult() {
      return this.result;
   }

   public DataValue retrieveProgress() {
      return this.result != null ? this.result.getProgress() : null;
   }

   public static class JsonProgress {
      private final DataValue progress;

      public JsonProgress(DataValue progress) {
         this.progress = progress;
      }

      public DataValue getProgress() {
         return this.progress;
      }
   }
}
