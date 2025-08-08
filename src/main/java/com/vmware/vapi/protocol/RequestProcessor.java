package com.vmware.vapi.protocol;

import com.vmware.vapi.core.ExecutionContext;
import com.vmware.vapi.data.DataValue;
import java.util.Map;
import org.apache.commons.lang.Validate;

public interface RequestProcessor {
   String UTF8_CHARSET = "UTF-8";
   String SECURITY_CONTEXT_KEY = "security_context";
   String SECURITY_PROC_METADATA_KEY = "security_processor_metadata";

   byte[] process(byte[] var1, Map<String, Object> var2, RequestProcessor.Request var3);

   public static final class Request {
      private final String serviceId;
      private final String operationId;
      private final ExecutionContext ctx;
      private final DataValue input;

      public Request(String serviceId, String operationId, ExecutionContext ctx, DataValue input) {
         Validate.notNull(serviceId);
         Validate.notNull(operationId);
         Validate.notNull(input);
         this.serviceId = serviceId;
         this.operationId = operationId;
         this.ctx = ctx;
         this.input = input;
      }

      public String getServiceId() {
         return this.serviceId;
      }

      public String getOperationId() {
         return this.operationId;
      }

      public ExecutionContext getCtx() {
         return this.ctx;
      }

      public DataValue getInput() {
         return this.input;
      }
   }
}
