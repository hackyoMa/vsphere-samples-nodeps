package com.vmware.vapi.internal.protocol.client.rest;

import com.vmware.vapi.data.DataValue;
import com.vmware.vapi.data.VoidValue;
import com.vmware.vapi.internal.protocol.client.rpc.HttpResponse;
import com.vmware.vapi.internal.protocol.common.DataValueBuilder;
import com.vmware.vapi.internal.protocol.common.DirectDeserializer;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class DefaultBodyConverter implements BodyConverter {
   private final DirectDeserializer deserializer;

   public DefaultBodyConverter(DirectDeserializer deserializer) {
      this.deserializer = deserializer;
   }

   public DataValue getResult(String serviceId, String operationId, HttpResponse response) {
      DataValueBuilder resultBuilder = new DataValueBuilder();
      InputStream stream = null;
      byte[] rawResponse = response.getBody();
      if (rawResponse != null && rawResponse.length != 0) {
         stream = new ByteArrayInputStream(rawResponse);

         try {
            this.deserializer.deserialize(resultBuilder, stream);
         } catch (IOException var8) {
            throw new RuntimeException(var8);
         }

         return resultBuilder.getResult();
      } else {
         return VoidValue.getInstance();
      }
   }
}
