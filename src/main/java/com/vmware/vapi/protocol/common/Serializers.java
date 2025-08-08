package com.vmware.vapi.protocol.common;

import com.vmware.vapi.internal.protocol.common.json.JsonMsgDeserializer2;
import com.vmware.vapi.internal.protocol.common.json.JsonMsgSerializer2;
import com.vmware.vapi.protocol.common.json.JsonRpcDeserializer;
import com.vmware.vapi.protocol.common.json.JsonRpcSerializer;

public class Serializers {
   public static JsonRpcSerializer newJsonRpcSerializer() {
      return new JsonMsgSerializer2();
   }

   public static JsonRpcDeserializer newJsonRpcDeserializer() {
      return new JsonMsgDeserializer2();
   }
}
