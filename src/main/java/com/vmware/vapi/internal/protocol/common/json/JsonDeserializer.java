package com.vmware.vapi.internal.protocol.common.json;

import com.fasterxml.jackson.core.JsonParseException;
import com.vmware.vapi.protocol.common.json.JsonRpcDeserializer;
import java.io.IOException;
import java.io.InputStream;

public interface JsonDeserializer extends JsonRpcDeserializer {
   JsonBaseResponse responseDeserialize(InputStream var1, JsonConstants.RequestType var2);

   JsonBaseRequest requestDeserialize(String var1) throws JsonInvalidMethodParamsException, JsonInvalidRequest, JsonInvalidDataValueException, JsonInvalidMethodException, JsonParseException, IOException;
}
