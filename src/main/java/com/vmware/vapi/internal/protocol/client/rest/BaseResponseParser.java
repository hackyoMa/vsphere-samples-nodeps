package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.core.MethodResult;
import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.ErrorValue;
import com.vmware.vapi.internal.protocol.client.rpc.HttpResponse;

public abstract class BaseResponseParser implements ResponseParser {
   public MethodResult parse(String serviceId, String operationId, HttpResponse response) {
      return this.isSuccessful(response) ? new MethodResult(this.parseBody(serviceId, operationId, response), (ErrorValue)null) : new MethodResult((DataValue)null, this.parseError(response));
   }

   protected boolean isSuccessful(HttpResponse response) {
      int statusCode = response.getStatusCode();
      return statusCode >= 200 && statusCode < 300;
   }

   protected abstract DataValue parseBody(String var1, String var2, HttpResponse var3);

   protected abstract ErrorValue parseError(HttpResponse var1);
}
